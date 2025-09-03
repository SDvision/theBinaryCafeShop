package com.theBinaryCafe.theBinaryCafeShop.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/**
 * JWT Authentication Entry Point
 * 
 * This class handles what happens when an unauthenticated user tries to access
 * a protected endpoint.
 * 
 * Instead of redirecting to a login page (traditional web apps), we return
 * a JSON error response because we're building a REST API.
 * 
 * When this triggers:
 * - User tries to access /api/* endpoints without valid JWT token
 * - JWT token is expired or malformed
 * - Authorization header is missing for protected endpoints
 * 
 * Response:
 * HTTP 401 Unauthorized with JSON error message
 */
@Component
public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint {

    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response,
                        AuthenticationException authException) throws IOException {
        
        // Set response status to 401 Unauthorized
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType("application/json");

        // Create error response
        Map<String, Object> errorDetails = new HashMap<>();
        errorDetails.put("message", "Unauthorized - Please provide a valid JWT token");
        errorDetails.put("status", 401);
        errorDetails.put("error", "Unauthorized");
        errorDetails.put("path", request.getRequestURI());
        errorDetails.put("timestamp", System.currentTimeMillis());
        
        // Additional helpful message for developers
        String authHeader = request.getHeader("Authorization");
        if (authHeader == null) {
            errorDetails.put("hint", "Missing Authorization header. Expected: 'Authorization: Bearer <token>'");
        } else if (!authHeader.startsWith("Bearer ")) {
            errorDetails.put("hint", "Invalid Authorization header format. Expected: 'Authorization: Bearer <token>'");
        } else {
            errorDetails.put("hint", "Invalid or expired JWT token");
        }

        // Convert to JSON and write response
        ObjectMapper objectMapper = new ObjectMapper();
        String jsonResponse = objectMapper.writeValueAsString(errorDetails);
        
        response.getWriter().write(jsonResponse);
    }
}