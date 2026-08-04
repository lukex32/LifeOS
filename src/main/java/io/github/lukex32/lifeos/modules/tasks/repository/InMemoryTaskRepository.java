package io.github.lukex32.lifeos.modules.tasks.repository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import io.github.lukex32.lifeos.modules.tasks.model.Task;

public class InMemoryTaskRepository implements TaskRepository{
     private final Map<String, Task> storage = new LinkedHashMap<>();

    @Override
    public void save(Task task) {
        storage.put(task.getId(), task);
    }

    @Override
    public Optional<Task> findById(String id) {
       return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<Task> findAll() {
      return new ArrayList<>(storage.values());
    }

    @Override
    public void delete(String id) {
       storage.remove(id); 
    }
}
