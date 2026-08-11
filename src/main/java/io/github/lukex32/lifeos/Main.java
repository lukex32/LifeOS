package io.github.lukex32.lifeos;

import java.nio.file.Path;

import io.github.lukex32.lifeos.core.db.Database;
import io.github.lukex32.lifeos.core.module.ModuleManager;
import io.github.lukex32.lifeos.core.user.repository.SqliteUserRepository;
import io.github.lukex32.lifeos.core.user.repository.UserRepository;
import io.github.lukex32.lifeos.core.user.service.UserService;
import io.github.lukex32.lifeos.modules.tasks.TasksModule;

public class Main {
    public static void main(String[] args) {
        try {
            Path dbFile = Path.of(System.getProperty("user.home"), ".lifeos", "lifeos.db");
            Database database = new Database(dbFile);
            UserRepository userRepository = new SqliteUserRepository(database.getConnection());
            UserService userService = new UserService(userRepository);

            ModuleManager moduleManager = new ModuleManager();
            TasksModule tasksModule = new TasksModule(database);
            moduleManager.register(tasksModule);
            moduleManager.initializeAll();

            userService.createUser("lukex32", "lukex32@example.com");
            userService.getAllUsers().forEach(t -> System.out.println(t.getUsername()));

            tasksModule.getTaskService().createTask("Set up LifeOS project");
            tasksModule.getTaskService().createTask("Design Tasks module");

            tasksModule.getTaskService().getAllTasks()
                    .forEach(t -> System.out.println("- " + t.getTitle() + " [done=" + t.isCompleted() + "]"));

            database.close();
            System.out.println("Done.");
        } catch (Throwable t) {
            t.printStackTrace();
        }
    }
}