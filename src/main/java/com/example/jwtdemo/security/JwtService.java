package com.example.jwtdemo.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service // Marks this class as a Spring service
public class JwtService {

    // Secret key used to sign and verify JWT tokens
    @Value("${jwt.secret}")
    private String secret;

    // Token expiration time in milliseconds
    @Value("${jwt.expiration}")
    private long expiration;

    // Generates a JWT token using username as subject
    public String generateToken(String username) {
        return Jwts.builder()
                .subject(username) // Sets username as token subject
                .issuedAt(new Date()) // Token creation time
                .expiration(new Date(System.currentTimeMillis() + expiration)) // Token expiry
                .signWith(Keys.hmacShaKeyFor(secret.getBytes())) // Signs token with secret key
                .compact();
    }

    // Extracts username (subject) from JWT token
    public String extractUsername(String token) {
        return Jwts.parser()
                .verifyWith(Keys.hmacShaKeyFor(secret.getBytes())) // Verifies token signature
                .build()
                .parseSignedClaims(token) // Parses and validates token
                .getPayload()
                .getSubject(); // Returns username
    }
}
