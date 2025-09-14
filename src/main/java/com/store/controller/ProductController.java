package com.store.controller;

import com.store.dto.ProductDto;
import com.store.entities.Admin;
import com.store.entities.AuthUtils;
import com.store.entities.Product;
import com.store.service.CategoryService;
import com.store.service.ProductService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


import java.io.IOException;


@Controller
@RequestMapping("/admin/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private AuthUtils authUtils;

    @GetMapping("/add")
    public String addProductForm(Model model) {
        Admin admin = authUtils.getCurrentAdmin();
        model.addAttribute("productDto", new ProductDto());
        model.addAttribute("categories", categoryService.getAllCategory(admin));
        return "product-add";
    }

    @PostMapping("/add")
    public String saveProduct(@ModelAttribute ProductDto productDto) throws IOException {
        Admin admin = authUtils.getCurrentAdmin();
        productService.addProduct(productDto, admin);
        return "redirect:/admin/products/all";
    }

    @GetMapping("/all")
    public String listProducts(Model model) {
        Admin admin = authUtils.getCurrentAdmin();
        model.addAttribute("products", productService.findAllProduct(admin));
        return "product-List";
    }

    @GetMapping("/edit/{id}")
    public String editProductForm(@PathVariable Long id, Model model) {
        Product product = productService.findByProductId(id);
        ProductDto dto = new ProductDto();

        dto.setProductName(product.getProductName());
        dto.setProduct_price(product.getProduct_price());
        dto.setProductColour(product.getProductColour());
        dto.setProductRam(product.getProductRam());
        dto.setProductRom(product.getProductRom());
        dto.setProductCamera(product.getProductCamera());
        dto.setProductProcessor(product.getProductProcessor());
        dto.setProductBattery(product.getProductBattery());
        dto.setProduct_otherDetails(product.getProduct_otherDetails());

        Admin admin = authUtils.getCurrentAdmin();
        model.addAttribute("productDto", dto);
        model.addAttribute("categories", categoryService.getAllCategory(admin));
        model.addAttribute("productId", id);
        return "product-edit";
    }

    @PostMapping("/update/{id}")
    public String updateProduct(@PathVariable Long id, @ModelAttribute ProductDto productDto) throws IOException {
        Admin admin = authUtils.getCurrentAdmin();
        productService.updateProduct(id, productDto, admin);  // ✅ pass admin
        return "redirect:/admin/products/all";
    }

    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable Long id) {
        Admin admin = authUtils.getCurrentAdmin();
        productService.removeProduct(id, admin);  // ✅ pass admin
        return "redirect:/admin/products/all";
    }
}

