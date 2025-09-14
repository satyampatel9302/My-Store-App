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
import com.store.service.UserAppService;
import com.store.service.WishlistService;

@Controller
@RequestMapping("/user")
public class LikeController {

	@Autowired
	private WishlistService wishlistService;
	
	@Autowired
	private UserAppService userAppService;
	
	
	
	   //  helper method
	   private UserApp getUser(UserDetails userDetails) {
	        return userAppService.getUserByEmail(userDetails.getUsername()); // use UserService
	    }
	
	   //  View Wishlist
    @GetMapping("/like")
    public String wishlistPage(Model model, @AuthenticationPrincipal UserDetails userDetails) {
        UserApp user = getUser(userDetails);
        model.addAttribute("wishlist", wishlistService.getWishlist(user));
        return "user/like";
    }
	
	
    //  Add to wishlist
    @PostMapping("/like/add/{productId}")
    public String addToWishlist(@PathVariable Long productId, @AuthenticationPrincipal UserDetails userDetails) {
        UserApp user = getUser(userDetails);
        wishlistService.addToWishlist(user, productId);
        return "redirect:/user/like";
    }
    
    // Wishlist Actions 
    @PostMapping("/like/remove/{id}")
    public String removeWishlist(@PathVariable Long id) {
        wishlistService.remove(id);
        return "redirect:/user/like";
    }
}
