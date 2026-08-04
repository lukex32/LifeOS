package io.github.lukex32.lifeos;

import io.github.lukex32.lifeos.core.module.ModuleManager;
import io.github.lukex32.lifeos.modules.tasks.TasksModule;

public class Main {
    public static void main(String[] args) {
        ModuleManager moduleManager = new ModuleManager();

        TasksModule tasksModule = new TasksModule();
        moduleManager.register(tasksModule);

        moduleManager.initializeAll();

        tasksModule.getTaskService().createTask("Set up LifeOS project");
        tasksModule.getTaskService().createTask("Design Tasks module");

        tasksModule.getTaskService().getAllTasks()
            .forEach(t -> System.out.println("- " + t.getTitle() + " [done=" + t.isCompleted() + "]"));
    }
}