package com.theBinaryCafe.theBinaryCafeShop.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Test Authentication Controller
 * 
 * This controller contains endpoints to test if JWT authentication is working properly.
 * These are temporary endpoints for testing - you can remove them later.
 * 
 * Test Scenarios:
 * 1. GET /api/test/protected - Requires valid JWT token
 * 2. GET /api/test/user-info - Shows current authenticated user info
 */
@RestController
@RequestMapping("/api/test")
public class TestAuthController {

    /**
     * Protected endpoint - requires JWT token
     * 
     * How to test:
     * 1. First register a user: POST /auth/register
     * 2. Then login: POST /auth/login (get JWT token from response)
     * 3. Call this endpoint with Authorization header:
     *    GET /api/test/protected
     *    Authorization: Bearer <your-jwt-token>
     * 
     * Expected responses:
     * - With valid token: 200 OK with success message
     * - Without token: 401 Unauthorized
     * - With expired token: 401 Unauthorized
     */
    @GetMapping("/protected")
    public ResponseEntity<String> protectedEndpoint() {
        // Get current authenticated user
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        
        return ResponseEntity.ok("Hello " + username + "! This is a protected endpoint. Your JWT authentication is working!");
    }

    /**
     * Get current user info from JWT token
     * 
     * This endpoint shows how to extract user information from the 
     * Spring Security context after JWT authentication.
     */
    @GetMapping("/user-info")
    public ResponseEntity<?> getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        
        if (authentication == null || !authentication.isAuthenticated()) {
            return ResponseEntity.status(401).body("Not authenticated");
        }
        
        // Create response with user info
        UserInfo userInfo = new UserInfo();
        userInfo.username = authentication.getName();
        userInfo.authenticated = authentication.isAuthenticated();
        userInfo.authorities = authentication.getAuthorities().toString();
        
        return ResponseEntity.ok(userInfo);
    }

    /**
     * Simple class to return user info as JSON
     */
    public static class UserInfo {
        public String username;
        public boolean authenticated;
        public String authorities;
        public String message = "JWT authentication successful";
    }
}