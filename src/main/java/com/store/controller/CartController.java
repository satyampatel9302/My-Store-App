package com.store.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import com.store.entities.UserApp;
import com.store.service.CartService;
import com.store.service.UserAppService;

@Controller
@RequestMapping("/user")
public class CartController {

	@Autowired
	private CartService cartService;
	
	@Autowired
	private UserAppService userAppService;
	

		
	  // ✅ helper method
	   private UserApp getUser(UserDetails userDetails) {
	        return userAppService.getUserByEmail(userDetails.getUsername()); // use UserService
	    }
	
	   // 🛒 View Cart
    @GetMapping("/cart")
    public String cartPage(Model model, @AuthenticationPrincipal UserDetails userDetails) {
        UserApp user = getUser(userDetails);
        model.addAttribute("cartItems", cartService.getCartItems(user));
        return "user/cart";
    }
	
	   // 🛒 Add to cart
    @PostMapping("/cart/add/{productId}")
    public String addToCart(@PathVariable Long productId, @AuthenticationPrincipal UserDetails userDetails) {
        UserApp user = getUser(userDetails);
        cartService.addToCart(user, productId);
        return "redirect:/user/cart";
    }
	
    
    @PostMapping("/cart/remove/{id}")
    public String removeItem(@PathVariable Long id) {
        cartService.remove(id);
        return "redirect:/user/cart";
    }
}
