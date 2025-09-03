package com.theBinaryCafe.theBinaryCafeShop.service;

import com.theBinaryCafe.theBinaryCafeShop.dto.LoginRequest;
import com.theBinaryCafe.theBinaryCafeShop.dto.LoginResponse;
import com.theBinaryCafe.theBinaryCafeShop.dto.RegisterRequest;
import com.theBinaryCafe.theBinaryCafeShop.dto.RegisterResponse;
import com.theBinaryCafe.theBinaryCafeShop.entity.User;
import com.theBinaryCafe.theBinaryCafeShop.repository.UserRepository;
import com.theBinaryCafe.theBinaryCafeShop.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * UserService - Business Logic Layer
 * 
 * This service handles all user-related operations:
 * - User registration with password encryption
 * - User authentication (login)
 * - Password validation using BCrypt
 * 
 * Why use a service layer?
 * 1. Separates business logic from controllers
 * 2. Makes code reusable (multiple controllers can use same service)
 * 3. Easier to test business logic
 * 4. Keeps controllers thin and focused on HTTP handling
 */
@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private JwtUtil jwtUtil;
    
    // BCrypt is a secure password hashing algorithm
    // It automatically handles salt generation and is resistant to rainbow table attacks
    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    /**
     * Register a new user
     * 
     * Process:
     * 1. Check if email already exists
     * 2. Hash the password using BCrypt
     * 3. Create new user entity
     * 4. Save to database
     * 5. Return response (without password data)
     * 
     * @param request - registration data from client
     * @return RegisterResponse with user info
     * @throws RuntimeException if email already exists
     */
    public RegisterResponse registerUser(RegisterRequest request) {
        // Check if user already exists
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("User with this email already exists");
        }
        
        // Hash the password - NEVER store plain text passwords!
        // BCrypt generates a unique salt for each password
        String hashedPassword = passwordEncoder.encode(request.getPassword());
        
        // Create new user
        User newUser = new User(
            request.getName(),
            request.getEmail(),
            hashedPassword
        );
        
        // Save to database
        User savedUser = userRepository.save(newUser);
        
        // Return response (no sensitive data)
        return new RegisterResponse(
            savedUser.getId(),
            savedUser.getEmail(),
            savedUser.getName(),
            "Registration successful! Please log in."
        );
    }

    /**
     * Authenticate user and generate JWT token
     * 
     * Process:
     * 1. Find user by email
     * 2. Verify password using BCrypt
     * 3. Generate JWT token if password matches
     * 4. Return token and user info
     * 
     * @param request - login credentials
     * @return LoginResponse with JWT token
     * @throws RuntimeException if credentials are invalid
     */
    public LoginResponse loginUser(LoginRequest request) {
        // Find user by email
        Optional<User> userOpt = userRepository.findByEmail(request.getEmail());
        if (userOpt.isEmpty()) {
            throw new RuntimeException("Invalid email or password");
        }
        
        User user = userOpt.get();
        
        // Verify password
        // BCrypt.checkpw compares plain text password with hashed version
        if (!passwordEncoder.matches(request.getPassword(), user.getPasswordHash())) {
            throw new RuntimeException("Invalid email or password");
        }
        
        // Generate JWT token
        String token = jwtUtil.generateToken(user.getEmail(), user.getId());
        
        // Return successful login response
        return new LoginResponse(
            token,
            user.getId(),
            user.getEmail(),
            user.getName(),
            "Login successful"
        );
    }

    /**
     * Find user by email
     * Used for JWT token validation
     * 
     * @param email - user's email
     * @return User if found
     */
    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    /**
     * Find user by ID
     * Used for getting user info from JWT token
     * 
     * @param userId - user's unique ID
     * @return User if found
     */
    public Optional<User> findById(String userId) {
        return userRepository.findById(userId);
    }
}