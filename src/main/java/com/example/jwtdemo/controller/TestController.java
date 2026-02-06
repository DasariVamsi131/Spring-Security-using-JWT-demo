package com.example.jwtdemo.controller;

import org.springframework.web.bind.annotation.*;

@RestController // Marks this class as a REST controller
@RequestMapping("/api") // Base path for secured APIs
public class TestController {

    @GetMapping("/hello") // Sample secured endpoint
    public String hello() {
        // This endpoint is accessible only after JWT authentication
        return "Hello, JWT Secured World!";
    }
}
