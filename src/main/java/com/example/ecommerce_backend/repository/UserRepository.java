package com.example.ecommerce_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ecommerce_backend.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

}
