package io.github.lukex32.lifeos;

import java.nio.file.Path;

import io.github.lukex32.lifeos.core.db.Database;
import io.github.lukex32.lifeos.core.module.ModuleManager;
import io.github.lukex32.lifeos.modules.tasks.TasksModule;

public class Main {
    public static void main(String[] args) {
        try {
            Path dbFile = Path.of(System.getProperty("user.home"), ".lifeos", "lifeos.db");
            Database database = new Database(dbFile);

            ModuleManager moduleManager = new ModuleManager();
            TasksModule tasksModule = new TasksModule(database);
            moduleManager.register(tasksModule);
            moduleManager.initializeAll();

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