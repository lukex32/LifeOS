package io.github.lukex32.lifeos.core.user.model;

import java.time.LocalDateTime;
import java.util.UUID;

public class User {
    private final String id;
    private String username;
    private String email;

    private LocalDateTime createdAt;
    private LocalDateTime lastLogIn;

    public User(String username, String email, LocalDateTime createdAt, LocalDateTime lastLogIn) {
        this.id = UUID.randomUUID().toString();
        this.username = username;
        this.email = email;
        this.createdAt = createdAt;
        this.lastLogIn = lastLogIn;
    }

    public User(String id, String username, String email, LocalDateTime createdAt, LocalDateTime lastLogIn) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.createdAt = createdAt;
        this.lastLogIn = lastLogIn;
    }

    public String getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getLastLogIn() {
        return lastLogIn;
    }

    public void setLastLogIn(LocalDateTime lastLogIn) {
        this.lastLogIn = lastLogIn;
    }
}
