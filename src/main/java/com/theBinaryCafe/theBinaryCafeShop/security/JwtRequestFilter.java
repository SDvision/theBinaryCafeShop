package com.theBinaryCafe.theBinaryCafeShop.security;

import com.theBinaryCafe.theBinaryCafeShop.entity.User;
import com.theBinaryCafe.theBinaryCafeShop.service.UserService;
import com.theBinaryCafe.theBinaryCafeShop.util.JwtUtil;
import io.jsonwebtoken.ExpiredJwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Optional;

/**
 * JWT Request Filter
 * 
 * This filter runs on EVERY request to check for JWT tokens.
 * It extends OncePerRequestFilter to ensure it only runs once per request.
 * 
 * How it works:
 * 1. Extract Authorization header from request
 * 2. Check if header starts with "Bearer "
 * 3. Extract JWT token after "Bearer "
 * 4. Validate token and extract user info
 * 5. If valid, set user as authenticated for this request
 * 6. If invalid/missing, user remains anonymous
 * 
 * Authorization Header Format:
 * Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
 */
@Component
public class JwtRequestFilter extends OncePerRequestFilter {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, 
                                  FilterChain chain) throws ServletException, IOException {

        // Get Authorization header
        final String requestTokenHeader = request.getHeader("Authorization");

        String username = null;
        String jwtToken = null;

        // JWT Token is in the form "Bearer token". Remove Bearer word and get only the token
        if (requestTokenHeader != null && requestTokenHeader.startsWith("Bearer ")) {
            jwtToken = requestTokenHeader.substring(7); // Remove "Bearer " (7 characters)
            try {
                username = jwtUtil.extractUsername(jwtToken);
            } catch (IllegalArgumentException e) {
                logger.error("Unable to get JWT Token");
            } catch (ExpiredJwtException e) {
                logger.error("JWT Token has expired");
            } catch (Exception e) {
                logger.error("Invalid JWT Token");
            }
        } else {
            // No token provided - this is okay for public endpoints
            logger.debug("JWT Token does not begin with Bearer String");
        }

        // If we have a username and no authentication is set yet
        if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {

            // Find user in database
            Optional<User> userOpt = userService.findByEmail(username);
            
            if (userOpt.isPresent()) {
                User user = userOpt.get();
                
                // Validate token
                if (jwtUtil.validateToken(jwtToken, user.getEmail())) {
                    
                    // Create UserDetails object for Spring Security
                    UserDetails userDetails = org.springframework.security.core.userdetails.User.builder()
                        .username(user.getEmail())
                        .password(user.getPasswordHash()) // Spring Security needs this but won't use it
                        .authorities(new ArrayList<>())   // We'll add roles later if needed
                        .build();

                    // Create authentication token
                    UsernamePasswordAuthenticationToken authToken = 
                        new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
                    
                    // Set additional details
                    authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                    
                    // Set authentication in Spring Security context
                    // This tells Spring Security that user is authenticated for this request
                    SecurityContextHolder.getContext().setAuthentication(authToken);
                }
            }
        }
        
        // Continue with the filter chain (next filter or controller)
        chain.doFilter(request, response);
    }
}