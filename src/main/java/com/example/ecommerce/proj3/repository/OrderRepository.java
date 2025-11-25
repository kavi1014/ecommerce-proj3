package com.example.ecommerce.proj3.repository;

import com.example.ecommerce.proj3.model.Order;
import com.example.ecommerce.proj3.model.Order.OrderStatus;
import com.example.ecommerce.proj3.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUser(User user);

    List<Order> findByUserOrderByCreatedAtDesc(User user);

    List<Order> findAllByOrderByCreatedAtDesc();


    long countByStatus(OrderStatus status);

}
