package com.theBinaryCafe.theBinaryCafeShop.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Register Request DTO
 * 
 * This class represents the data that client sends when creating a new account.
 * Example JSON:
 * {
 *   "name": "John Doe",
 *   "email": "john@example.com",
 *   "password": "mySecurePassword123"
 * }
 * 
 * Validations:
 * - name: must not be blank, 2-80 characters
 * - email: must be valid email format, not blank, max 160 characters
 * - password: must not be blank, minimum 6 characters for security
 */
public class RegisterRequest {
    
    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 80, message = "Name must be between 2 and 80 characters")
    private String name;
    
    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    @Size(max = 160, message = "Email must not exceed 160 characters")
    private String email;
    
    @NotBlank(message = "Password is required")
    @Size(min = 6, message = "Password must be at least 6 characters long")
    private String password;

    // Default constructor
    public RegisterRequest() {}

    // Constructor with parameters
    public RegisterRequest(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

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