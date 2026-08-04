package io.github.lukex32.lifeos.modules.tasks.service;

import java.util.List;
import java.util.NoSuchElementException;

import io.github.lukex32.lifeos.modules.tasks.model.Task;
import io.github.lukex32.lifeos.modules.tasks.repository.TaskRepository;

public class TaskService {
    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public Task createTask(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Task title cannot be empty");
        }
        Task task = new Task(title);
        repository.save(task);
        return task;
    }

    public List<Task> getAllTasks() {
        return repository.findAll();
    }

    public void completeTask(String id) {
        repository.findById(id)
                .ifPresentOrElse(
                        Task::complete,
                        () -> {
                            throw new NoSuchElementException("No task with id " + id);
                        });
    }
}
