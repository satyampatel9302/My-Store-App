package com.store.controller;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.store.entities.Admin;
import com.store.entities.AuthUtils;
import com.store.entities.Category;
import com.store.service.CategoryService;

@Controller
@RequestMapping("/admin/category")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private AuthUtils authUtils;  // ✅ get logged-in admin

    //  Show form to add category
    @GetMapping("/add")
    public String addgetCategory(Model model) {
        model.addAttribute("category", new Category());
        return "add-category";
    }

    @PostMapping("/add")
    public String addpostCategory(
            @RequestParam("categoryName") String categoryName,
            @RequestParam("imageFile") MultipartFile file
    ) throws IOException {
        Admin admin = authUtils.getCurrentAdmin();

        Category category = new Category();
        category.setCategoryName(categoryName);

        categoryService.addCategory(category, admin, file);
        return "redirect:/admin/category/all";
    }

    //  Show all categories
    @GetMapping("/all")
    public String getAllCategory(Model model) {
        Admin admin = authUtils.getCurrentAdmin();
        model.addAttribute("categories", categoryService.getAllCategory(admin));
        return "show-category";
    }

    //  Delete category
    @GetMapping("/delete/{id}")
    public String deleteCategory(@PathVariable("id") Long id) {
        Admin admin = authUtils.getCurrentAdmin();
        categoryService.removeCategory(id, admin);
        return "redirect:/admin/category/all";
    }

    //  Show update form
    @GetMapping("/update/{id}")
    public String updateForm(@PathVariable("id") Long id, Model model) {
        Category category = categoryService.getById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));
        model.addAttribute("category", category);
        return "update-category";  // 👉 needs a file input too
    }

    //  Save updated category (with optional image update)
    @PostMapping("/update/{id}")
    public String updateCategory(
            @PathVariable("id") Long id,
            @RequestParam("categoryName") String categoryName,
            @RequestParam(value = "imageFile", required = false) MultipartFile file
    ) throws IOException {
        Admin admin = authUtils.getCurrentAdmin();

        Category updatedCategory = new Category();
        updatedCategory.setCategoryName(categoryName);

        categoryService.updateCategory(id, updatedCategory, admin, file);
        return "redirect:/admin/category/all";
    }
}
