package com.store.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.store.entities.Cart;
import com.store.entities.UserApp;
import com.store.repository.CartRepository;
import com.store.service.CartService;
import com.store.service.EmailService;
import com.store.service.OrderService;
import com.store.service.UserAppService;

@Controller
@RequestMapping("/user")
public class PurchaseController {

	
	@Autowired
	private UserAppService userAppService;
	
	@Autowired
	private OrderService orderService;
	
	@Autowired
	private CartService cartService;
	
	@Autowired
	private CartRepository cartRepository;
	
	@Autowired
	private EmailService emailService;
	
	
	
	  private UserApp getUser(UserDetails userDetails) {
	        return userAppService.getUserByEmail(userDetails.getUsername()); // use UserService
	    }
	  
	  
	  // ✅ Show Orders Page
	    @GetMapping("/orders")
	    public String showOrders(Model model,@AuthenticationPrincipal UserDetails userDetails) {
	   	 UserApp user = getUser(userDetails);
	        model.addAttribute("orders", orderService.getOrdersByUser(user));
	        return "user/orders"; // 👈 create orders.html
	    }
	  
	  // 🛒 Direct Purchase
	    @GetMapping("/purchase/{id}")
	    public String purchase(@PathVariable("id") Long id, @AuthenticationPrincipal UserDetails userDetails) {
	    	 UserApp user = getUser(userDetails);
	        // ✅ Get cart item
	    	 Cart cart = cartRepository.findByIdAndUser(id, user)
	    		        .orElseThrow(() -> new RuntimeException("Cart item not found for this user"));
           
	        // ✅ Create order
	        orderService.createOrder(user, cart.getProduct(), cart.getQuantity());

	        // ✅ Mark as purchased
	        cartService.markAsPurchased(id);
             
	        return "redirect:/user/orders"; // 👈 redirect to orders page
	    }
}
