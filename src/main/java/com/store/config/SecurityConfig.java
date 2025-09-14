package com.store.config;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import com.store.service.CustomAdminDetailsService;

import com.store.service.CustomUserDetailsService;


@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private CustomAdminDetailsService adminDetailsService;

    @Autowired
    private CustomUserDetailsService userDetailsService;
    
 

    @Bean
    public SecurityFilterChain adminSecurity(HttpSecurity http) throws Exception {
        http
            .securityMatcher("/admin/**") // apply to /admin URLs only
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/admin/login", "/admin/register","/admin/home").permitAll()
                .requestMatchers("/admin/master/**").hasRole("MASTER")
                .requestMatchers("/admin/**").hasAnyRole("NORMAL", "MASTER")
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                .loginPage("/admin/login")
                .loginProcessingUrl("/admin/login")
                .defaultSuccessUrl("/admin/dashboard", true)
                .failureUrl("/admin/login?error=true")
                .permitAll()
            )
            .exceptionHandling(ex -> ex
                    .authenticationEntryPoint(new CustomAuthenticationAdminEntryPoint()) // handle unauthenticated users
                    .accessDeniedPage("/admin/login") // for logged in but unauthorized users
                )
            .logout(logout -> logout
                .logoutUrl("/admin/logout")
                .logoutSuccessUrl("/admin/login?logout")
                .permitAll()
            )
            .authenticationProvider(adminAuthProvider());

        return http.build();
    }

    @Bean
    public SecurityFilterChain userSecurity(HttpSecurity http) throws Exception {
        http
        .csrf(csrf -> csrf.disable()) // ❌ not for production
            .securityMatcher("/user/**")
            .authorizeHttpRequests(auth -> auth
                // ✅ Public pages
                .requestMatchers(
               
                	"/user/chat/",
                	"/user/ask",
                    "/user/register",
                    "/user/login",
                    "/user/home",
                    "/user/shop",
                    "/user/category/**"
                ).permitAll()

                // ✅ Requires login
                .requestMatchers(
                    "/user/cart/**",
                    "/user/like/**",
                    "/user/purchase/**"
                ).hasRole("USER")

                // ✅ fallback: any other /user/** also requires USER
                .anyRequest().hasRole("USER")
            )
            .formLogin(form -> form
                .loginPage("/user/login")
                .loginProcessingUrl("/user/login")
                .defaultSuccessUrl("/user/shop", true)
                .failureUrl("/user/login?error=true")
                .permitAll()
            )
            
            .exceptionHandling(ex -> ex
                    .authenticationEntryPoint(new CustomAuthenticationEntryPoint()) // handle unauthenticated users
                    .accessDeniedPage("/user/login") // for logged in but unauthorized users
                )
            .logout(logout -> logout
                .logoutUrl("/user/logout")
                .logoutSuccessUrl("/user/login?logout")
                .permitAll()
            )
            .authenticationProvider(userAuthProvider());

        return http.build();
    }

  
    
    @Bean
    public AuthenticationProvider adminAuthProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(adminDetailsService);
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }

    @Bean
    public AuthenticationProvider userAuthProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
