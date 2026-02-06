package com.example.jwtdemo.controller;

import com.example.jwtdemo.dto.*;
import com.example.jwtdemo.entity.User;
import com.example.jwtdemo.repository.UserRepository;
import com.example.jwtdemo.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController // Marks this class as a REST controller
@RequestMapping("/auth") // Base URL for authentication APIs
@RequiredArgsConstructor // Constructor-based dependency injection
public class AuthController {

    // Used to authenticate username and password
    private final AuthenticationManager authManager;

    // Service responsible for generating JWT tokens
    private final JwtService jwtService;

    // Repository for saving and fetching user data
    private final UserRepository userRepository;

    // Used to hash passwords before storing in DB
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/register") // Registers a new user
    public String register(@RequestBody AuthRequest request) {

        // Create new user entity
        User user = User.builder()
                .username(request.getUsername())
                // Password is encrypted using BCrypt
                .password(passwordEncoder.encode(request.getPassword()))
                // Default role assigned to new user
                .role("USER")
                .build();

        // Save user to database
        userRepository.save(user);

        return "User registered successfully";
    }

    @PostMapping("/login") // Authenticates user and returns JWT token
    public AuthResponse login(@RequestBody AuthRequest request) {

        // Validates username and password
        authManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        // Generate JWT token after successful authentication
        String token = jwtService.generateToken(request.getUsername());

        // Return token to client
        return new AuthResponse(token);
    }
}
