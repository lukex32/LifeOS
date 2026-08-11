package io.github.lukex32.lifeos.core.user.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;

import io.github.lukex32.lifeos.core.user.model.User;
import io.github.lukex32.lifeos.core.user.repository.UserRepository;

public class UserService {
    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public User createUser(String username, String email) {
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("User username cannot be empty");
        }
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("User email cannot be empty");
        }
        User user = new User(username, email, LocalDateTime.now(), null);
        repository.save(user);
        return user;
    }

    public List<User> getAllUsers() {
        return repository.findAll();
    }

    public void recordLogin(String userId) {
        User user = repository.findById(userId)
                .orElseThrow(() -> new NoSuchElementException("No user with id " + userId));
        user.setLastLogIn(LocalDateTime.now());
        repository.save(user);
    }
}
