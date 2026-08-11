package io.github.lukex32.lifeos.core.user.repository;

import java.util.List;
import java.util.Optional;

import io.github.lukex32.lifeos.core.user.model.User;

public interface UserRepository {
    void save(User user);
    Optional<User> findById(String id); 
    List<User> findAll();
    void delete(String id);   
} 
