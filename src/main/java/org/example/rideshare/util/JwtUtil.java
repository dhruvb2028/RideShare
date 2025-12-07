package org.example.rideshare.util;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * Utility class for JWT token operations.
 * Handles token generation, validation, and claims extraction.
 */
@Component
public class JwtUtil {

    // Secret key for signing tokens (change in production!)
    private final String signingKey = "SUPER_SECRET_KEY";
    
    // Token validity: 24 hours in milliseconds
    private final long tokenValidity = 86400000L;

    /**
     * Generates a JWT token for authenticated user.
     * 
     * @param username Username to embed in token
     * @param role User role (PASSENGER/DRIVER)
     * @return JWT token string
     */
    public String generateToken(String username, String role) {
        // Prepare custom claims
        Map<String, Object> tokenClaims = new HashMap<>();
        tokenClaims.put("role", role);

        // Calculate token expiration timestamp
        long currentTime = System.currentTimeMillis();
        Date expirationDate = new Date(currentTime + tokenValidity);
        
        // Build and sign the token
        return Jwts.builder()
                .setClaims(tokenClaims)
                .setSubject(username)
                .setIssuedAt(new Date(currentTime))
                .setExpiration(expirationDate)
                .signWith(SignatureAlgorithm.HS256, signingKey)
                .compact();
    }

    /**
     * Extracts username from JWT token.
     * 
     * @param jwtToken The JWT token string
     * @return Extracted username
     */
    public String extractUsername(String jwtToken) {
        return Jwts.parser()
                .setSigningKey(signingKey)
                .parseClaimsJws(jwtToken)
                .getBody()
                .getSubject();
    }

    /**
     * Extracts user role from JWT token claims.
     * 
     * @param jwtToken The JWT token string
     * @return Extracted role (PASSENGER/DRIVER)
     */
    public String extractRole(String jwtToken) {
        return (String) Jwts.parser()
                .setSigningKey(signingKey)
                .parseClaimsJws(jwtToken)
                .getBody()
                .get("role");
    }
}
