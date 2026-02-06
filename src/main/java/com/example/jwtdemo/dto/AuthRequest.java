package com.example.jwtdemo.dto;

import lombok.Data;

@Data // Generates getters, setters, toString, equals, and hashCode
public class AuthRequest {

    // Username provided during login or registration
    private String username;

    // Plain-text password (will be encrypted before storing)
    private String password;
}
