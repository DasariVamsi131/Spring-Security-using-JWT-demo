package com.example.jwtdemo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data // Generates getters, setters, equals, hashCode, toString
@AllArgsConstructor // Generates constructor with all fields
public class AuthResponse {

    // JWT token returned after successful authentication
    private String token;
}
