package com.theBinaryCafe.theBinaryCafeShop.dto;

/**
 * Register Response DTO
 * 
 * This class represents the data sent back to client after successful registration.
 * Example JSON response:
 * {
 *   "userId": "123e4567-e89b-12d3-a456-426614174000",
 *   "email": "user@example.com",
 *   "name": "John Doe",
 *   "message": "Registration successful! Please log in."
 * }
 * 
 * Note: We don't return a token here. User needs to login after registration.
 * This is a common pattern for security - forces user to verify they know their password.
 */
public class RegisterResponse {
    
    private String userId;     // User's unique ID
    private String email;      // User's email
    private String name;       // User's display name
    private String message;    // Success message

    // Default constructor
    public RegisterResponse() {}

    // Constructor with parameters
    public RegisterResponse(String userId, String email, String name, String message) {
        this.userId = userId;
        this.email = email;
        this.name = name;
        this.message = message;
    }

    // Getters and setters
    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}