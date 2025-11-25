package com.example.ecommerce.proj3.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ecommerce.proj3.model.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> { }
