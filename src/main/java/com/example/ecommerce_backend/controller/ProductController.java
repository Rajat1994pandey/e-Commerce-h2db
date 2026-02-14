package com.example.ecommerce_backend.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ecommerce_backend.entity.Product;
import com.example.ecommerce_backend.repository.ProductRepository;

@RestController
@RequestMapping("/api/products")
public class ProductController {
	
	  private final ProductRepository repo;
	  public ProductController(ProductRepository repo) {
		  this.repo = repo;
	  }
	  @PostMapping
      public Product create(@RequestBody Product product) {
    	  return repo.save(product);
      }
	  @GetMapping
	   public List<Product>getAll(){
		   return repo.findAll();
	   }
}
