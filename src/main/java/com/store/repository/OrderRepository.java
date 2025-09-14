package com.store.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.store.entities.Order;
import com.store.entities.UserApp;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUser(UserApp user);
}
