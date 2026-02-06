package com.example.jwtdemo.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity // Marks this class as a JPA entity
@Table(name = "users") // Maps entity to "users" table
@Data // Generates getters, setters, equals, hashCode, toString
@NoArgsConstructor // No-args constructor for JPA
@AllArgsConstructor // All-args constructor
@Builder // Enables builder pattern for object creation
public class User {

    @Id // Primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-increment ID
    private Long id;

    @Column(unique = true) // Username must be unique
    private String username;

    // Encrypted password stored in database
    private String password;

    // User role (e.g., USER, ADMIN)
    private String role;
}
