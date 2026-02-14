package com.example.ecommerce_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ecommerce_backend.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Object> {

}
