package com.store.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.store.entities.Order;

@Service
public class EmailService {

    private final JavaMailSender mailSender;
    
    @Value("${spring.mail.properties.mail.smtp.from}")
    private String fromEmail;

    public EmailService(JavaMailSender mailSender, @Value("${spring.mail.properties.mail.smtp.from}") String fromEmail) {
        this.mailSender = mailSender;
        this.fromEmail = fromEmail;
    }

 
    
    public void sendWelcomeEmail(String toEmail) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(fromEmail);
        message.setTo(toEmail);
        message.setSubject("Welcome to MobileMart - Your One-Stop Mobile Shop!");

        message.setText("Hello " + toEmail + ",\n\n"
            + "Welcome to MobileMart!\n\n"
            + "We're excited to have you on board. At MobileMart, we offer the best mobile deals, top brands, and fast delivery right to your doorstep.\n\n"
            + "Explore our platform to discover:\n"
            + "- The latest smartphones at unbeatable prices\n"
            + "- Secure and easy checkout process\n"
            + "- Exclusive member-only discounts\n"
            + "- Hassle-free returns and 24/7 customer support\n\n"
            + "Start exploring now and experience why thousands trust MobileMart for their mobile needs.\n\n"
            + "Happy Shopping!\n\n"
            + "Best regards,\n"
            + "The MobileMart Team");

        mailSender.send(message);
    }


    
 
    
    public void sendProductOrderEmail(String toEmail, List<Order> orders) {
        System.out.println("➡️ Sending order email to: " + toEmail);

        try {
            StringBuilder content = new StringBuilder();
            content.append("Hello ").append(toEmail).append(",\n\n");
            content.append("🛒 Thank you for shopping with us at MobileMart!\n\n");
            content.append("We're excited to confirm your order. Here are your order details:\n\n");

            for (Order order : orders) {
                content.append("📦 Product: ").append(order.getProduct().getProductName()).append("\n");
                content.append("📄 Quantity: ").append(order.getQuantity()).append("\n");
                content.append("💰 Total Price: ₹").append(order.getTotalPrice()).append("\n");
                content.append("📅 Order Date: ").append(order.getOrderDate()).append("\n");
                content.append("--------------------------------------------------\n");
            }

            content.append("\n✅ Your order is being processed and will be shipped shortly.\n");
            content.append("🚚 You’ll receive another email once it’s on the way.\n\n");
            content.append("If you have any questions, feel free to contact our support team.\n\n");
            content.append("Thanks again for choosing MobileMart!\n");
            content.append("Warm regards,\nThe MobileMart Team");

            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromEmail);
            message.setTo(toEmail);
            message.setSubject("🛒 Order Confirmation - MobileMart");
            message.setText(content.toString());

            mailSender.send(message);

            System.out.println("✅ Order email sent successfully to: " + toEmail);

        } catch (Exception e) {
            System.out.println("❌ Failed to send order confirmation email.");
            e.printStackTrace();
        }
    }


}
