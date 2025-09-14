package com.store.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.store.entities.UserApp;
import com.store.repository.UserAppRepository;
import com.store.service.EmailService;
import com.store.service.UserAppService;


@Controller
@RequestMapping("/user")
public class UserAppController {

    @Autowired
    private UserAppService userAppService;
    
    @Autowired
    private EmailService emailService;
    
    @Autowired
    private UserAppRepository userRepo;
    
    // === Show user registration form ===
    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("user", new UserApp());
        return "user/register";
    }


    @PostMapping("/register")
    public String processRegistration(@ModelAttribute("user") UserApp user, Model model) {

        // ✅ 1. Check if email already exists BEFORE saving
    	if (!userRepo.findAllByEmail(user.getEmail()).isEmpty()) {
    	    model.addAttribute("emailError", "This email is already registered.");
    	    return "user/register";
    	}


        // ✅ 2. Now it's safe to save the user
        userAppService.registerUser(user);

        // ✅ 3. Send welcome email
        emailService.sendWelcomeEmail(user.getEmail());

        // ✅ 4. Redirect to login with success message
        return "redirect:/user/login?registered=true";
    }


    // === Show user login page ===
    @GetMapping("/login")
    public String showLoginPage() {
        return "user/login";
    }
    
    @GetMapping("/please-login")
    public String pleaseLoginPage() {
        return "redirect:/user/login";
    } 
    
    
    @GetMapping("/profile")
    public String userProfile(Model model, @AuthenticationPrincipal UserDetails userDetails) {
        UserApp user = userAppService.getUserByEmail(userDetails.getUsername());
        model.addAttribute("user", user);
        return "user/profile";
    }

    @PostMapping("/custom-logout")
    public String logout(@AuthenticationPrincipal UserDetails userDetails) {
        UserApp user = userAppService.getUserByEmail(userDetails.getUsername());
        return "redirect:/login?logout";
    }
    
  
}