package io.github.lukex32.lifeos.modules.tasks.model;

import java.util.UUID;

public class Task {
    private final String id;
    private String title;
    private boolean completed;

    public Task(String title) {
        this(UUID.randomUUID().toString(), title, false);
    }

     public Task(String id, String title, boolean completed) {
        this.id = id;
        this.title = title;
        this.completed = completed;
    }

    public String getTitle() {
        return title;
    }

    public String getId() {
        return id;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void complete() {
        this.completed = true;
    }

}
