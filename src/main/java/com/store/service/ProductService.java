package com.store.service;

import java.io.IOException;

import java.util.ArrayList;
import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.store.dto.ProductDto;
import com.store.entities.Admin;
import com.store.entities.Product;
import com.store.entityRoles.Role;
import com.store.repository.ProductRepository;

@Service
public class ProductService {
	
	@Autowired
	private ProductRepository productRepository;
	
	@Autowired
	private CategoryService categoryService;
	
	private final String uploadDir = "src/main/resources/static/productImg/";
	
	
	//add products
	public void addProduct(ProductDto productDto, Admin admin) throws IOException {
		
		Product product = new Product();
		
		product.setProductName(productDto.getProductName());
		product.setProduct_price(productDto.getProduct_price());
		product.setProductColour(productDto.getProductColour());
		product.setProductBattery(productDto.getProductBattery());
		product.setProductCamera(productDto.getProductCamera());
		product.setProductProcessor(productDto.getProductProcessor());
		product.setProductRam(productDto.getProductRam());
		product.setProductRom(productDto.getProductRom());
		product.setProduct_otherDetails(productDto.getProduct_otherDetails());
		product.setCategory(categoryService.getById(productDto.getCategoryId()).get());
		
		  product.setAdmin(admin); // link admin

	    // --- Use existing primary image without copying ---
	    if (!productDto.getPrimaryImage().isEmpty()) {
	        String originalName = productDto.getPrimaryImage().getOriginalFilename();
	        product.setProduct_primaryImg("/productImg/" + originalName);
	    }

	    // --- Use multiple existing images without copying ---
	    List<String> imageList = new ArrayList<>();
	    if (productDto.getProductImages() != null) {
	        for (MultipartFile file : productDto.getProductImages()) {
	            if (!file.isEmpty()) {
	                String originalName = file.getOriginalFilename();
	                imageList.add("/productImg/" + originalName);
	            }
	        }
	    }
	    product.setProductImages(imageList);

	    productRepository.save(product);
	}
	
	
	
	public void updateProduct(Long id, ProductDto productDto, Admin admin) throws IOException {
	    Product product = findByProductId(id);

	    if (product != null) {
	        // 🔹 Master Admin can update anything
	        // 🔹 Normal Admin can update only their own product
	        if (admin.getRole() == Role.MASTER || product.getAdmin().getId().equals(admin.getId())) {

	            product.setProductName(productDto.getProductName());
	            product.setProduct_price(productDto.getProduct_price());
	            product.setProductColour(productDto.getProductColour());
	            product.setProductBattery(productDto.getProductBattery());
	            product.setProductCamera(productDto.getProductCamera());
	            product.setProductProcessor(productDto.getProductProcessor());
	            product.setProductRam(productDto.getProductRam());
	            product.setProductRom(productDto.getProductRom());
	            product.setProduct_otherDetails(productDto.getProduct_otherDetails());
	            product.setCategory(categoryService.getById(productDto.getCategoryId()).orElse(null));

	            // ✅ Update primary image if provided
	            if (productDto.getPrimaryImage() != null && !productDto.getPrimaryImage().isEmpty()) {
	                String originalName = productDto.getPrimaryImage().getOriginalFilename();
	                product.setProduct_primaryImg("/productImg/" + originalName);
	            }

	            // ✅ Update other images if provided
	            if (productDto.getProductImages() != null && !productDto.getProductImages().isEmpty()) {
	                List<String> imageList = new ArrayList<>();
	                for (MultipartFile file : productDto.getProductImages()) {
	                    if (!file.isEmpty()) {
	                        String originalName = file.getOriginalFilename();
	                        imageList.add("/productImg/" + originalName);
	                    }
	                }
	                product.setProductImages(imageList);
	            }

	            productRepository.save(product);
	        } else {
	            throw new RuntimeException("Unauthorized update attempt!"); // 🚫 prevent hacking
	        }
	    }
	}
	
    public List<Product> findAllProduct(Admin admin) {
        if (admin.getRole() == Role.MASTER) {
            return productRepository.findAll();
        }
        return productRepository.findByAdmin(admin);
    }
	
	public List<Product> findAllProductForUser(){
		return productRepository.findAll();
	}
	
	//Find By Product Id
	public Product findByProductId(Long id){
		return productRepository.findById(id).orElse(null);
	}
	
    public void removeProduct(Long id, Admin admin) {
        Product product = productRepository.findById(id).orElseThrow();
        if (admin.getRole() == Role.MASTER || product.getAdmin().getId().equals(admin.getId())) {
            productRepository.deleteById(id);
        } else {
            throw new RuntimeException("Unauthorized delete");
        }
    }
		
}
