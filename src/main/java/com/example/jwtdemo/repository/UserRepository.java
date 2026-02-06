package com.example.jwtdemo.repository;

import com.example.jwtdemo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

// Repository interface for User entity
public interface UserRepository extends JpaRepository<User, Long> {

    // Finds a user by username (used during authentication)
    Optional<User> findByUsername(String username);
}
