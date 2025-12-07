package org.example.rideshare.controller;

import org.example.rideshare.dto.LoginRequest;
import org.example.rideshare.dto.RegisterRequest;
import org.example.rideshare.service.AuthService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST controller handling authentication operations.
 * Provides registration and login endpoints.
 */
@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authenticationService;

    public AuthController(AuthService authenticationService) {
        this.authenticationService = authenticationService;
    }

    /**
     * Endpoint for new user registration.
     */
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest registrationData) {
        String result = authenticationService.register(registrationData);
        return ResponseEntity.ok(result);
    }

    /**
     * Endpoint for user authentication and token generation.
     */
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest credentials) {
        String token = authenticationService.login(credentials);
        return ResponseEntity.ok(token);
    }
}
