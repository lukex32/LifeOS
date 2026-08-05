package io.github.lukex32.lifeos.modules.tasks;

import io.github.lukex32.lifeos.core.db.Database;
import io.github.lukex32.lifeos.core.module.Module;
import io.github.lukex32.lifeos.modules.tasks.repository.SqliteTaskRepository;
import io.github.lukex32.lifeos.modules.tasks.repository.TaskRepository;
import io.github.lukex32.lifeos.modules.tasks.service.TaskService;

public class TasksModule implements Module {
    private final Database database;
    private TaskService taskService;

    public TasksModule(Database database) {
        this.database = database;
    }

    @Override
    public String getId() {
        return "tasks";
    }

    @Override
    public String getName() {
        return "Task";
    }

    @Override
    public void initialize() {
        TaskRepository repository = new SqliteTaskRepository(database.getConnection());
        this.taskService = new TaskService(repository);
        System.out.println("Tasks module initialized.");
    }

    @Override
    public void shutdown() {
        System.out.println("Tasks module shut down.");
    }

    public TaskService getTaskService() {
        return taskService;
    }

}
