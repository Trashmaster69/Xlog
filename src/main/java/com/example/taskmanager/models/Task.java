package com.example.taskmanager.models;

public class Task {
    private int id;
    private String name;
    private String difficulty;

    public Task(int id, String name, String difficulty) {
        this.id = id;
        this.name = name;
        this.difficulty = difficulty;
    }

    public Task(String name, String difficulty) {
        this.name = name;
        this.difficulty = difficulty;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getDifficulty() { return difficulty; }
}
