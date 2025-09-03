package com.theBinaryCafe.theBinaryCafeShop.entity;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

/**
 * User Entity
 * 
 * This class represents a user in our database.
 * It maps to the 'users' table with these columns:
 * - id: unique identifier (UUID)
 * - name: user's display name
 * - email: user's email (used for login)
 * - password_hash: encrypted password (never store plain text!)
 * - role: user role (USER, ADMIN, etc.)
 * - created_at: when account was created
 * 
 * Security Notes:
 * - We store password_hash, never the actual password
 * - Email is used as username for login
 * - Each user gets a unique UUID as their ID
 */
@Entity
@Table(name = "users")
public class User {
    
    @Id 
    @Column(length = 36) 
    private String id = UUID.randomUUID().toString();
    
    @Column(nullable = false, length = 80) 
    private String name;
    
    @Column(nullable = false, length = 160, unique = true) 
    private String email;
    
    @Column(name = "password_hash", nullable = false, length = 255) 
    private String passwordHash;
    
    @Column(nullable = false, length = 20) 
    private String role = "USER";
    
    @Column(name = "created_at", nullable = false) 
    private Instant createdAt = Instant.now();

    // Default constructor (required by JPA)
    public User() {}
    
    // Constructor for creating new users
    public User(String name, String email, String passwordHash) {
        this.name = name;
        this.email = email;
        this.passwordHash = passwordHash;
    }

    // Getters and setters (required for JPA and JSON serialization)
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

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

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }
}
