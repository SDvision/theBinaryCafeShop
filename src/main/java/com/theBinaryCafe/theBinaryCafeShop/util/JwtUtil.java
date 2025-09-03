package com.theBinaryCafe.theBinaryCafeShop.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

/**
 * JWT Utility Class
 * 
 * This class handles all JWT operations:
 * - Creating tokens when users log in
 * - Validating tokens on each request
 * - Extracting user information from tokens
 * 
 * How JWT works:
 * 1. User logs in with username/password
 * 2. Server validates credentials and creates a JWT token
 * 3. Client stores this token (usually in localStorage or cookie)
 * 4. Client sends token in Authorization header: "Bearer <token>"
 * 5. Server validates token on each request
 */
@Component
public class JwtUtil {

    // Secret key for signing JWT tokens - should be in application.properties
    // We'll use a default for now, but in production this should be environment-specific
    @Value("${jwt.secret:mySecretKeyForTheBinaryCafeShopThatShouldBeLongEnoughForHS256Algorithm}")
    private String secret;
    
    // Token validity duration - 24 hours (86400000 ms)
    @Value("${jwt.expiration:86400000}")
    private Long jwtExpiration;

    /**
     * Generate JWT token for a user
     * @param userEmail - user's email (used as username)
     * @param userId - unique user ID
     * @return JWT token string
     */
    public String generateToken(String userEmail, String userId) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("userId", userId);  // Store user ID in token payload
        return createToken(claims, userEmail);
    }

    /**
     * Create the actual JWT token
     * @param claims - additional data to store in token
     * @param subject - main identifier (user email)
     * @return JWT token string
     */
    private String createToken(Map<String, Object> claims, String subject) {
        return Jwts.builder()
                .setClaims(claims)                    // Set custom claims (userId)
                .setSubject(subject)                  // Set subject (user email)
                .setIssuedAt(new Date(System.currentTimeMillis()))  // When token was created
                .setExpiration(new Date(System.currentTimeMillis() + jwtExpiration))  // When token expires
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)  // Sign with secret key
                .compact();
    }

    /**
     * Get the secret key for signing/validating tokens
     * @return SecretKey object
     */
    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(secret.getBytes());
    }

    /**
     * Extract username (email) from JWT token
     * @param token - JWT token
     * @return user email
     */
    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    /**
     * Extract user ID from JWT token
     * @param token - JWT token
     * @return user ID
     */
    public String extractUserId(String token) {
        return extractClaim(token, claims -> claims.get("userId", String.class));
    }

    /**
     * Extract expiration date from JWT token
     * @param token - JWT token
     * @return expiration date
     */
    public Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    /**
     * Extract any claim from JWT token using a function
     * @param token - JWT token
     * @param claimsResolver - function to extract specific claim
     * @return extracted claim
     */
    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    /**
     * Extract all claims from JWT token
     * @param token - JWT token
     * @return all claims
     */
    private Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    /**
     * Check if JWT token has expired
     * @param token - JWT token
     * @return true if expired, false if still valid
     */
    private Boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    /**
     * Validate JWT token
     * @param token - JWT token
     * @param userEmail - expected user email
     * @return true if token is valid and belongs to the user
     */
    public Boolean validateToken(String token, String userEmail) {
        final String username = extractUsername(token);
        return (username.equals(userEmail) && !isTokenExpired(token));
    }
}