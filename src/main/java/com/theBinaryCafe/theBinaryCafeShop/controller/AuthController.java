package com.theBinaryCafe.theBinaryCafeShop.controller;

import com.theBinaryCafe.theBinaryCafeShop.dto.LoginRequest;
import com.theBinaryCafe.theBinaryCafeShop.dto.LoginResponse;
import com.theBinaryCafe.theBinaryCafeShop.dto.RegisterRequest;
import com.theBinaryCafe.theBinaryCafeShop.dto.RegisterResponse;
import com.theBinaryCafe.theBinaryCafeShop.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * AuthController - Authentication Endpoints
 * 
 * This controller handles user authentication:
 * - POST /auth/register - Create new user account
 * - POST /auth/login - Authenticate user and get JWT token
 * 
 * URL Structure:
 * - Base URL: http://localhost:8080/auth
 * - Register: http://localhost:8080/auth/register
 * - Login: http://localhost:8080/auth/login
 * 
 * How to test these endpoints:
 * 
 * 1. Register a new user:
 * POST /auth/register
 * Content-Type: application/json
 * {
 *   "name": "John Doe",
 *   "email": "john@example.com", 
 *   "password": "securePassword123"
 * }
 * 
 * 2. Login with the user:
 * POST /auth/login
 * Content-Type: application/json
 * {
 *   "email": "john@example.com",
 *   "password": "securePassword123"
 * }
 * 
 * The login response will include a JWT token that you use for other endpoints.
 */
@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*") // Allow frontend to call these endpoints
public class AuthController {

    @Autowired
    private UserService userService;

    /**
     * Register new user
     * 
     * HTTP Method: POST
     * URL: /auth/register
     * Request Body: RegisterRequest (JSON)
     * Response: RegisterResponse with user info (201 Created)
     * 
     * @param request - User registration data
     * @return ResponseEntity with registration result
     */
    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest request) {
        try {
            // @Valid annotation triggers validation on RegisterRequest
            // If validation fails, Spring returns 400 Bad Request automatically
            RegisterResponse response = userService.registerUser(request);
            
            // Return 201 CREATED with user info
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
            
        } catch (RuntimeException e) {
            // Handle business logic errors (e.g., email already exists)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ErrorResponse(e.getMessage()));
        } catch (Exception e) {
            // Handle unexpected errors
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ErrorResponse("Registration failed. Please try again."));
        }
    }

    /**
     * Login user
     * 
     * HTTP Method: POST
     * URL: /auth/login
     * Request Body: LoginRequest (JSON)
     * Response: LoginResponse with JWT token (200 OK)
     * 
     * @param request - User login credentials
     * @return ResponseEntity with login result and JWT token
     */
    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest request) {
        try {
            // Authenticate user and generate token
            LoginResponse response = userService.loginUser(request);
            
            // Return 200 OK with token
            return ResponseEntity.ok(response);
            
        } catch (RuntimeException e) {
            // Handle authentication errors (invalid credentials)
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new ErrorResponse(e.getMessage()));
        } catch (Exception e) {
            // Handle unexpected errors
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ErrorResponse("Login failed. Please try again."));
        }
    }

    /**
     * Test endpoint to check if auth controller is working
     * This can be removed later - it's just for development/testing
     */
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Auth controller is working!");
    }

    /**
     * Simple error response class
     * Used to return consistent error messages
     */
    public static class ErrorResponse {
        private String message;
        private long timestamp = System.currentTimeMillis();

        public ErrorResponse(String message) {
            this.message = message;
        }

        // Getters for JSON serialization
        public String getMessage() { return message; }
        public long getTimestamp() { return timestamp; }
    }
}