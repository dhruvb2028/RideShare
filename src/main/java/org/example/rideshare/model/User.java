package org.example.rideshare.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * Entity class representing user accounts in the system.
 * Stores authentication credentials and role information.
 * Mapped to 'users' collection in MongoDB.
 */
@Document(collection = "users")
public class User {

    @Id
    private String id;

    private String role; // PASSENGER or DRIVER
    private String username;
    private String password; // BCrypt encrypted

    // Getter and Setter methods
    
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
