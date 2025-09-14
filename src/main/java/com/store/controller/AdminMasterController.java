package com.store.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.store.entities.Admin;
import com.store.entities.Category;
import com.store.entities.Product;
import com.store.entityRoles.Role;
import com.store.service.AdminService;

@Controller
@RequestMapping("/admin/master")
public class AdminMasterController {

    private final AdminService adminService;

    public AdminMasterController(AdminService adminService) {
        this.adminService = adminService;
    }

    // Show all admins
    @GetMapping("/manage")
    public String manageAdmins(Model model) {
        model.addAttribute("admins", adminService.getAllAdmins());
        return "admin-manage";
    }

    // Delete admin
    @GetMapping("/delete/{id}")
    public String deleteAdmin(@PathVariable Long id, Model model) {
      try {
    	  adminService.deleteAdmin(id);
        return "redirect:/admin/master/manage";
    } catch (Exception e) {
        model.addAttribute("errorMessage", 
                "⚠️ Please clear assigned categories/products before deleting this admin.");
            return "admin-delete-error";
        }
    
    }
    
    

    // Change role
    @GetMapping("/promote/{id}")
    public String promoteToMaster(@PathVariable Long id) {
        adminService.updateRole(id, Role.MASTER);
        return "redirect:/admin/master/manage";
    }

    @GetMapping("/demote/{id}")
    public String demoteToNormal(@PathVariable Long id) {
        adminService.updateRole(id, Role.NORMAL);
        return "redirect:/admin/master/manage";
    }
    
    
    @GetMapping("/view/{id}")
    public String viewAdminDashboard(@PathVariable Long id, Model model) {
        // fetch admin by ID
        Admin admin = adminService.findById(id);

        if (admin == null) {
            return "redirect:/admin/manage"; // if not found
        }

        // Fetch categories and products only for this admin
        List<Category> categories = admin.getCategories();
        List<Product> products = admin.getProducts();

        model.addAttribute("admin", admin);
        model.addAttribute("totalCategories", categories != null ? categories.size() : 0);
        model.addAttribute("totalProducts", products != null ? products.size() : 0);
        model.addAttribute("categories", categories);
        model.addAttribute("products", products);

        return "admin-viewDashboard"; // one common page for viewing
    }

}
