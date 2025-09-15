package com.store.controller;

import com.store.entities.Admin;
import com.store.entities.UserApp;
import com.store.repository.AdminRepository;
import com.store.service.AdminService;
import com.store.service.EmailService;
import com.store.service.OrderService;
import com.store.service.UserAppService;

import jakarta.annotation.PostConstruct;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {
	
	@Autowired
	private EmailService emailService;

	@Autowired
	private AdminRepository adminRepository;
	
	@Autowired
	private OrderService orderService;
	
	@Autowired
	private UserAppService userAppService;
	
    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }
    
    
    
    private UserApp getUser(UserDetails userDetails) {
        return userAppService.getUserByEmail(userDetails.getUsername()); // use UserService
    }
    
    
    @GetMapping("/home")
    public String welcomeAdmin() {
    	return "admin-welcome";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "admin-login";
    }

    @GetMapping("/register")
    public String registerForm(Model model) {
        model.addAttribute("admin", new Admin());
        return "admin-register";
    }

    @PostMapping("/register")
    public String registerAdmin(@ModelAttribute Admin admin, Model model) {
    	
    	if (!adminRepository.findByEmail(admin.getEmail()).isEmpty()) {
    		model.addAttribute("emailError", "This email is already registered !!");
    		return "admin-register";
    	}
    	
        adminService.registerAdmin(admin, false); // Normal admin
        emailService.sendWelcomeEmail(admin.getEmail());
        return "redirect:/admin/login";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model, Principal principal) {
        // get logged-in admin email/username
        String email = principal.getName();

        Admin admin = adminService.findByUsername(email); // fetch admin from DB
        int totalCategories = admin.getCategories() != null ? admin.getCategories().size() : 0;
        int totalProducts = admin.getProducts() != null ? admin.getProducts().size() : 0;

        model.addAttribute("admin", admin);
        model.addAttribute("totalCategories", totalCategories);
        model.addAttribute("totalProducts", totalProducts);

        return "admin-dashboard";
    }

    
    @GetMapping("/logout")
    public String logoutPage() {
        return "admin-logout";
    }
    
    
    @GetMapping("/order")
    public String getOrder(Model model ) {
    	
    	model.addAttribute("orders", orderService.getAllOeder());
    	
    	return "admin-order";
    }
    
 /*   @Value("${DB_URL}")
    private String dbUrl;

    @PostConstruct
    public void printEnv() {
        System.out.println("DB URL: " + dbUrl);
    }
*/
}
