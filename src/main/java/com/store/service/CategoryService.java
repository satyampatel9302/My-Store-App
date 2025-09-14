package com.store.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.store.entities.Admin;
import com.store.entities.Category;
import com.store.entityRoles.Role;
import com.store.repository.CategoryRepository;

@Service
public class CategoryService {
	
    @Autowired
    private CategoryRepository categoryRepository;
    
    // Save images inside resources (manual upload) OR switch to uploads folder if you want runtime uploads
    private final String uploadDir = "src/main/resources/static/categoryImg/";

    // Get by id
    public Optional<Category> getById(Long id) {
        return categoryRepository.findById(id);
    }

    // Get by name
    public Optional<Category> getByName(String categoryName) {
        return categoryRepository.findByCategoryName(categoryName);
    }

    public void removeCategory(Long id, Admin admin) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        if (admin.getRole() == Role.MASTER || category.getAdmin().getId().equals(admin.getId())) {
            categoryRepository.delete(category);
        } else {
            throw new RuntimeException("Unauthorized delete attempt!");
        }
    }

    public List<Category> getAllCategory(Admin admin) {
        if (admin.getRole() == Role.MASTER) {
            return categoryRepository.findAll(); // Master sees everything
        }
        return categoryRepository.findByAdmin(admin); // Normal admin only sees own
    }

    public List<Category> getAllCategoryForUser(){
        return categoryRepository.findAll();
    }

    // ✅ Add category with single image
    public void addCategory(Category category, Admin admin, MultipartFile file) throws IOException {

        if (file != null && !file.isEmpty()) {
            // keep same file name like ProductService
            String originalName = file.getOriginalFilename();
            category.setCategory_img("/categoryImg/" + originalName);
            
            // (Optional) If you actually want to save/copy file into the folder:
            Path fileNameAndPath = Paths.get(uploadDir, originalName);
            Files.createDirectories(fileNameAndPath.getParent());
            Files.write(fileNameAndPath, file.getBytes());
        }

        category.setAdmin(admin);
        categoryRepository.save(category);
    }

    // ✅ Update category with single image
    public void updateCategory(Long id, Category updatedCategory, Admin admin, MultipartFile file) throws IOException {
        Category existing = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        if (admin.getRole() == Role.MASTER || existing.getAdmin().getId().equals(admin.getId())) {
            existing.setCategoryName(updatedCategory.getCategoryName());

            if (file != null && !file.isEmpty()) {
                String originalName = file.getOriginalFilename();
                existing.setCategory_img("/categoryImg/" + originalName);

                // (Optional) save into folder
                Path fileNameAndPath = Paths.get(uploadDir, originalName);
                Files.createDirectories(fileNameAndPath.getParent());
                Files.write(fileNameAndPath, file.getBytes());
            }

            categoryRepository.save(existing);
        } else {
            throw new RuntimeException("Unauthorized update attempt!");
        }
    }
}
