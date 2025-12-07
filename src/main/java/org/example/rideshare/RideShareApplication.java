package org.example.rideshare;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

/**
 * QuickRide Backend Application - Main Entry Point
 * 
 * Spring Boot application providing REST APIs for ride-sharing platform.
 * Features: JWT authentication, MongoDB Atlas integration, role-based access.
 * 
 * @author Dhruv
 * @version 2.0.0
 */
@SpringBootApplication
@EnableMongoRepositories(basePackages = "org.example.rideshare.repository")
public class RideShareApplication {

    public static void main(String[] args) {
        SpringApplication.run(RideShareApplication.class, args);
        
        // Display startup confirmation
        System.out.println("\\n========================================");
        System.out.println("  QuickRide API Server is Running!");
        System.out.println("  Access at: http://localhost:8080");
        System.out.println("========================================\\n");
    }

}
