package io.github.lukex32.lifeos.core.user.service;

import java.time.LocalDateTime;

import io.github.lukex32.lifeos.core.user.model.User;
import io.github.lukex32.lifeos.core.user.repository.UserRepository;

public class UserService {
    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public User createUser(String username, String email, LocalDateTime createdAt, LocalDateTime lastLogIn) {
        if(username == null || username.isBlank()) {
            throw new IllegalArgumentException("User username cannot be empty");
        }
        User user = new User(username, email, createdAt, lastLogIn);
        repository.save(user);
        return user;
    }
}
