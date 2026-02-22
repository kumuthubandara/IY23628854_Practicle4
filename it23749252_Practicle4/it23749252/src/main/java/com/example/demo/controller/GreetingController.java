package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetingController {
    
    // 1. Basic greeting endpoint
    @GetMapping("/greet")
    public String greet() {
        return "Welcome to Spring Boot!";
    }
    
    // 2. Personalized greeting with path variable
    // 3. Extension: Optional query parameter for custom message
    @GetMapping("/greet/{name}")
    public String greetWithName(
            @PathVariable String name,
            @RequestParam(required = false) String message) {
        
        // If custom message is provided, use it
        if (message != null && !message.isEmpty()) {
            return "Hello " + name + "! " + message;
        }
        
        // Default message
        return "Hello " + name + "! Welcome to Spring Boot!";
    }
}