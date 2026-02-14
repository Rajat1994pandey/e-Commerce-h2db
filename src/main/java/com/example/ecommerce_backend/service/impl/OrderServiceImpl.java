package com.example.ecommerce_backend.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.ecommerce_backend.dto.OrderRequestDTO;
import com.example.ecommerce_backend.entity.Order;
import com.example.ecommerce_backend.entity.Product;
import com.example.ecommerce_backend.entity.User;
import com.example.ecommerce_backend.repository.OrderRepository;
import com.example.ecommerce_backend.repository.ProductRepository;
import com.example.ecommerce_backend.repository.UserRepository;
import com.example.ecommerce_backend.service.OrderService;

import jakarta.persistence.EntityNotFoundException;
@Service
public class OrderServiceImpl implements OrderService {
	
	private final UserRepository userRepo;
	private final ProductRepository productRepo;
	private final OrderRepository orderRepo;
	
	public OrderServiceImpl(UserRepository userRepo, ProductRepository productRepo, OrderRepository orderRepo) {
		   this.userRepo = userRepo;
		   this.productRepo = productRepo;
		   this.orderRepo = orderRepo;
		  }
	@Override
	public Order placeOrder(OrderRequestDTO dto) {
		  User user = userRepo.findById(dto.getUserId()).orElseThrow(() -> new EntityNotFoundException("User not found"));
		  
		   Product product = productRepo.findById(dto.getProductId()).orElseThrow(() -> new EntityNotFoundException("Product not found"));
		   
		   Order order = new Order();
		   order.setUser(user);
		   order.setProduct(product);
		   order.setQuantity(dto.getQuantity());
		   
		   return orderRepo.save(order);
	}
	@Override
	public List<Order> getAllOrders() {
		return orderRepo.findAll();
	}
	

}
