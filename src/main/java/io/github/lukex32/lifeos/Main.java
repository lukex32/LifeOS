package io.github.lukex32;

import io.github.lukex32.lifeos.core.module.ModuleManager;

public class Main {
    public static void main(String[] args) {
        ModuleManager moduleManager = new ModuleManager();

        // modules will be registered here manually, e.g.:
        // moduleManager.register(new TasksModule());

        moduleManager.initializeAll();

        System.out.println("LifeOS started.");
    }
}