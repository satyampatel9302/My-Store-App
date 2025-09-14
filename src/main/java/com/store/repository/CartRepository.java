package com.store.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.store.entities.Cart;
import com.store.entities.Product;
import com.store.entities.UserApp;

public interface CartRepository extends JpaRepository<Cart, Long> {
    List<Cart> findByUser(UserApp user);
    Optional<Cart> findByUserAndProduct(UserApp user, Product product);
    Optional<Cart> findByIdAndUser(Long id, UserApp user); // 👈 new
}