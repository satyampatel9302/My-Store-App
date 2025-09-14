package com.store.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.stereotype.Service;

import com.store.entities.Order;
import com.store.entities.Product;
import com.store.entities.UserApp;
import com.store.repository.OrderRepository;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;
    
    @Autowired
    private EmailService emailService;
   
    
    @Value("${spring.mail.properties.mail.smtp.from}")
    private String fromEmail;



    public List<Order> getOrdersByUser(UserApp user) {
        return orderRepository.findByUser(user);
    }
    
    public List<Order> getAllOeder(){
    	return orderRepository.findAll();
    }

    public void saveOrder(Order order) {
        orderRepository.save(order);
    }
    
    
 

    public void createOrder(UserApp user, Product product, int quantity) {
        Order order = new Order();
        order.setUser(user);
        order.setProduct(product);
        order.setQuantity(quantity); // Make sure you store it
        order.setStatus("PLACED");
        order.setOrderDate(LocalDateTime.now());
        orderRepository.save(order);

        List<Order> userOrders = orderRepository.findByUser(user);
        emailService.sendProductOrderEmail(user.getEmail(), userOrders);
    }

}

