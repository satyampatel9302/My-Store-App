package com.store.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.store.entities.Category;
import com.store.entities.Product;
import com.store.service.CategoryService;
import com.store.service.ProductService;

@Controller
@RequestMapping("/user")
public class HomeController {

	@Autowired
	private CategoryService categoryService;
	
	@Autowired
	private ProductService productService;
	
	// 🏠 Home Page
    @GetMapping("/home")
    public String home(Model model) {
        model.addAttribute("categories", categoryService.getAllCategoryForUser());
        return "user/home";
    }
    
 

    // 📂 Show Products by Category
    @GetMapping("/category/{id}")
    public String productsByCategory(@PathVariable Long id, Model model) {
        Category category = categoryService.getById(id).orElse(null);
        List<Product> products = productService.findAllProductForUser()
                .stream()
                .filter(p -> p.getCategory().getId().equals(id))
                .toList();

        model.addAttribute("category", category);
        model.addAttribute("products", products);
        return "user/categoryProducts";
    }

    // 🛍 Shop Page
    @GetMapping("/shop")
    public String shop(Model model) {
        model.addAttribute("products", productService.findAllProductForUser());
        return "user/shop";
    }
    
    // Show single product details
    @GetMapping("/product/{id}")
    public String viewProduct(@PathVariable("id") Long id, Model model) {
        Product product = productService.findByProductId(id);

        if (product == null) {
            // Handle not found (you can redirect or show error page)
            return "redirect:/user/shop?notfound=true";
        }

        model.addAttribute("product", product);
        return "user/product-view"; // -> product-detail.html
    }

}
