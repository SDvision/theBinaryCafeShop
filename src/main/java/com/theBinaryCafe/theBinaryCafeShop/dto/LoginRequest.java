package com.theBinaryCafe.theBinaryCafeShop.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/**
 * Login Request DTO
 * 
 * This class represents the data that client sends when logging in.
 * Example JSON:
 * {
 *   "email": "user@example.com",
 *   "password": "myPassword123"
 * }
 * 
 * Validations:
 * - email: must be valid email format and not blank
 * - password: must not be blank
 */
public class LoginRequest {
    
    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    private String email;
    
    @NotBlank(message = "Password is required")
    private String password;

    // Default constructor (required for JSON deserialization)
    public LoginRequest() {}

    // Constructor with parameters
    public LoginRequest(String email, String password) {
        this.email = email;
        this.password = password;
    }

    // Getters and setters (required for JSON serialization/deserialization)
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}