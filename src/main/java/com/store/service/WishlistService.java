package com.store.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.store.entities.Product;
import com.store.entities.UserApp;
import com.store.entities.Wishlist;
import com.store.repository.WishlistRepository;

@Service
public class WishlistService {

    @Autowired
    private WishlistRepository wishlistRepository;

    @Autowired
    private ProductService productService;

    public void addToWishlist(UserApp user, Long productId) {
        Product product = productService.findByProductId(productId);
        if (wishlistRepository.findByUserAndProduct(user, product).isEmpty()) {
            Wishlist wishlist = new Wishlist();
            wishlist.setUser(user);
            wishlist.setProduct(product);
            wishlistRepository.save(wishlist);
        }
    }

    public List<Wishlist> getWishlist(UserApp user) {
        return wishlistRepository.findByUser(user);
    }

    public void remove(Long id) {
        wishlistRepository.deleteById(id);
    }
}