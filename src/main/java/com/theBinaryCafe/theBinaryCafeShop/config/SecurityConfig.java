package com.theBinaryCafe.theBinaryCafeShop.config;

import com.theBinaryCafe.theBinaryCafeShop.security.JwtAuthenticationEntryPoint;
import com.theBinaryCafe.theBinaryCafeShop.security.JwtRequestFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

/**
 * Spring Security Configuration
 * 
 * This class configures how Spring Security handles authentication and authorization.
 * 
 * Key Concepts:
 * 1. **Stateless Authentication**: We use JWT tokens instead of server-side sessions
 * 2. **Filter Chain**: Each request goes through security filters before reaching controllers
 * 3. **Public vs Protected Endpoints**: Some URLs are public (login/register), others need authentication
 * 
 * Security Flow:
 * 1. Request comes in
 * 2. JwtRequestFilter checks for JWT token in Authorization header
 * 3. If valid token found, user is authenticated for this request
 * 4. If no token or invalid token, user is anonymous
 * 5. Protected endpoints reject anonymous users
 * 6. Public endpoints allow everyone
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;

    @Autowired
    private JwtRequestFilter jwtRequestFilter;

    /**
     * Password encoder bean - used throughout the application
     * BCrypt is a secure hashing algorithm that includes salt generation
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * Main security configuration
     * This method defines which URLs are public and which require authentication
     */
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            // Disable CSRF (Cross-Site Request Forgery) protection
            // We can disable this because we're using JWT tokens (stateless)
            // CSRF attacks rely on cookies/sessions, which we don't use
            .csrf(csrf -> csrf.disable())
            
            // Configure which URLs require authentication
            .authorizeHttpRequests(authz -> authz
                // Public endpoints - anyone can access without authentication
                .requestMatchers("/auth/**").permitAll()           // /auth/login, /auth/register
                .requestMatchers("/test/**").permitAll()           // Your existing test endpoints
                .requestMatchers("/actuator/**").permitAll()       // Health checks, metrics
                .requestMatchers("/error").permitAll()             // Spring Boot error pages
                
                // Protected endpoints - require valid JWT token
                .requestMatchers("/api/**").authenticated()         // All /api/* endpoints need auth
                
                // All other requests require authentication
                .anyRequest().authenticated()
            )
            
            // Configure exception handling
            // When unauthorized request is made, use our custom entry point
            .exceptionHandling(ex -> ex
                .authenticationEntryPoint(jwtAuthenticationEntryPoint)
            )
            
            // Configure session management
            // STATELESS = no server-side sessions, rely only on JWT tokens
            .sessionManagement(session -> session
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            );

        // Add our JWT filter before Spring Security's username/password filter
        // This means JWT authentication happens first
        http.addFilterBefore(jwtRequestFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}