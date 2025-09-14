package com.store.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.store.entities.Cart;
import com.store.entities.Order;
import com.store.entities.Product;
import com.store.entities.UserApp;
import com.store.repository.CartRepository;
import com.store.service.CartService;
import com.store.service.EmailService;
import com.store.service.OrderService;
import com.store.service.UserAppService;

@Controller
@RequestMapping("/user")
public class CheckoutService {

	@Autowired
	private UserAppService userAppService;
	
	@Autowired
	private CartRepository cartRepository;
	
	@Autowired
	private OrderService orderService;
	
	@Autowired
	private CartService cartService;
	
	@Autowired
	private EmailService emailService;
	
	

    //  helper method
   private UserApp getUser(UserDetails userDetails) {
        return userAppService.getUserByEmail(userDetails.getUsername()); // use UserService
    }
    
	
	 //  Show Checkout Page
    @GetMapping("/checkout/{cartId}")
    public String showCheckout(@PathVariable("cartId") Long cartId, Model model,  @AuthenticationPrincipal UserDetails userDetails) {
    	 UserApp user = getUser(userDetails);
    	 Cart cart = cartRepository.findByIdAndUser(cartId, user)
    		        .orElseThrow(() -> new RuntimeException("Cart item not found for this user"));


        model.addAttribute("cartItem", cart);
        return "user/checkout"; // 👈 checkout.html
    }


    //  Submit Checkout Form → Create Order
    @PostMapping("/checkout/{cartId}")
    public String placeOrder(
            @PathVariable("cartId") Long cartId,
            @RequestParam("customerName") String customerName,
            @RequestParam("address") String address,
            @RequestParam("phone") String phone,
            @AuthenticationPrincipal UserDetails userDetails
    ) {
    	 UserApp user = getUser(userDetails);
    	 Cart cart = cartRepository.findByIdAndUser(cartId, user)
    		        .orElseThrow(() -> new RuntimeException("Cart item not found for this user"));


        // ✅ Create order
        Order order = new Order();
        order.setUser(user);
        order.setProduct(cart.getProduct());
        order.setQuantity(cart.getQuantity());
        order.setTotalPrice(cart.getProduct().getProduct_price() * cart.getQuantity());
        order.setStatus("PLACED");
        order.setOrderDate(LocalDateTime.now());

        // Save shipping info
        order.setCustomerName(customerName);
        order.setShippingAddress(address);
        order.setPhone(phone);

        orderService.saveOrder(order);
        emailService.sendProductOrderEmail(user.getEmail(), List.of(order));

        // ✅ Mark cart purchased
        cartService.markAsPurchased(cartId);

        return "redirect:/user/orders"; // 👈 go to orders page
    }
    
 

}
