package com.theBinaryCafe.theBinaryCafeShop.dto;

/**
 * Login Response DTO
 * 
 * This class represents the data sent back to client after successful login.
 * Example JSON response:
 * {
 *   "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
 *   "userId": "123e4567-e89b-12d3-a456-426614174000",
 *   "email": "user@example.com",
 *   "name": "John Doe",
 *   "message": "Login successful"
 * }
 * 
 * The token is what the client will use for subsequent authenticated requests.
 * Client should store this token and send it in Authorization header:
 * Authorization: Bearer <token>
 */
public class LoginResponse {
    
    private String token;      // JWT token for authentication
    private String userId;     // User's unique ID
    private String email;      // User's email
    private String name;       // User's display name
    private String message;    // Success message

    // Default constructor
    public LoginResponse() {}

    // Constructor with parameters
    public LoginResponse(String token, String userId, String email, String name, String message) {
        this.token = token;
        this.userId = userId;
        this.email = email;
        this.name = name;
        this.message = message;
    }

    // Getters and setters
    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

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