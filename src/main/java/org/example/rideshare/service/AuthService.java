package org.example.rideshare.service;

import org.example.rideshare.dto.LoginRequest;
import org.example.rideshare.dto.RegisterRequest;
import org.example.rideshare.model.User;
import org.example.rideshare.repository.UserRepository;
import org.example.rideshare.util.JwtUtil;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * Authentication service handling user registration and login operations.
 * Manages password encryption and JWT token generation.
 */
@Service
public class AuthService {

    private final UserRepository userRepo;
    private final PasswordEncoder encoder;
    private final JwtUtil tokenUtil;

    public AuthService(UserRepository userRepo,
                       PasswordEncoder encoder,
                       JwtUtil tokenUtil) {
        this.userRepo = userRepo;
        this.encoder = encoder;
        this.tokenUtil = tokenUtil;
    }

    /**
     * Registers a new user account in the system.
     * Encrypts password before storage.
     * 
     * @param request Registration details (username, password, role)
     * @return Success message
     */
    public String register(RegisterRequest request) {
        // Create new user entity
        User newAccount = new User();
        newAccount.setUsername(request.getUsername());
        
        // Encrypt password with BCrypt
        String encryptedPassword = encoder.encode(request.getPassword());
        newAccount.setPassword(encryptedPassword);
        
        newAccount.setRole(request.getRole());

        // Persist to database
        userRepo.save(newAccount);

        return "User registered!";
    }

    /**
     * Authenticates user credentials and generates JWT token.
     * 
     * @param request Login credentials (username, password)
     * @return JWT token string or error message
     */
    public String login(LoginRequest request) {
        // Lookup user account by username
        User existingUser = userRepo.findByUsername(request.getUsername());

        // Validate user exists
        if (existingUser == null) {
            return "Invalid username or password";
        }
        
        // Verify password matches stored hash
        boolean passwordMatches = encoder.matches(request.getPassword(), existingUser.getPassword());
        if (!passwordMatches) {
            return "Invalid username or password";
        }

        // Generate and return JWT token
        return tokenUtil.generateToken(existingUser.getUsername(), existingUser.getRole());
    }
}
