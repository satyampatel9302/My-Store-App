package com.store.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.store.entities.Cart;
import com.store.entities.Product;
import com.store.entities.UserApp;
import com.store.repository.CartRepository;
import com.store.service.ProductService;

@Service
public class CartService {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private ProductService productService;

    public void addToCart(UserApp user, Long productId) {
        Product product = productService.findByProductId(productId);
        Cart cart = cartRepository.findByUserAndProduct(user, product).orElse(null);

        if (cart != null) {
            cart.setQuantity(cart.getQuantity() + 1);
        } else {
            cart = new Cart();
            cart.setUser(user);
            cart.setProduct(product);
            cart.setQuantity(1);
        }
        cartRepository.save(cart);
    }

    public List<Cart> getCartItems(UserApp user) {
        return cartRepository.findByUser(user);
    }

    public void remove(Long id) {
        cartRepository.deleteById(id);
    }

    // ✅ Mark a cart item as purchased
    public void markAsPurchased(Long id) {
        Cart cart = cartRepository.findById(id).orElseThrow();
        cart.setPurchased(true);
        cartRepository.save(cart);
    }
}
