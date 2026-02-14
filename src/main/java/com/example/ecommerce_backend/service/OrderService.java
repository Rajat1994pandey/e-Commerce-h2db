package com.example.ecommerce_backend.service;

import java.util.List;

import com.example.ecommerce_backend.dto.OrderRequestDTO;
import com.example.ecommerce_backend.entity.Order;

public interface OrderService {
	Order placeOrder(OrderRequestDTO dto);
	List<Order> getAllOrders();

}