package com.example.ecommerce_backend.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ecommerce_backend.dto.OrderRequestDTO;
import com.example.ecommerce_backend.entity.Order;
import com.example.ecommerce_backend.service.OrderService;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService service;
    
    public OrderController(OrderService service) {
    	this.service = service;
    }
    @PostMapping
     public Order place(@RequestBody OrderRequestDTO dto) {
    	 return service.placeOrder(dto);
     }
     @GetMapping
    public List<Order>getAll(){
    	return service.getAllOrders();
    }
}
