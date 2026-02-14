package com.example.ecommerce_backend.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ecommerce_backend.entity.User;
import com.example.ecommerce_backend.repository.UserRepository;

@RestController
@RequestMapping("/api/users")

public class UserController {
	private final UserRepository repo;
	public UserController(UserRepository repo) {
		
		this.repo = repo;
	}
   @PostMapping
	public User create(@RequestBody User user) {
		return repo.save(user);
	}
	@GetMapping
	 public List<User> getAll(){
		 return repo.findAll();
	 }
	
}
