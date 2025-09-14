package com.store.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.store.entities.Product;
import com.store.entities.UserApp;
import com.store.entities.Wishlist;

public interface WishlistRepository extends JpaRepository<Wishlist, Long> {
    List<Wishlist> findByUser(UserApp user);
    Optional<Wishlist> findByUserAndProduct(UserApp user, Product product);
}