package io.github.lukex32.lifeos.modules.tasks.repository;

import java.util.List;
import java.util.Optional;

import io.github.lukex32.lifeos.modules.tasks.model.Task;

public interface TaskRepository {
    void save(Task task);
    Optional<Task> findById(String id); 
    List<Task> findAll();
    void delete(String id);  
}