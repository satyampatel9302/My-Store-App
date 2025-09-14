package com.store.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.store.entities.Admin;
import com.store.entities.Product;

public interface ProductRepository  extends JpaRepository<Product, Long> {
 
	    List<Product> findByCategoryId(Long id);
	    
	    
	    List<Product> findByAdmin(Admin admin);

}
