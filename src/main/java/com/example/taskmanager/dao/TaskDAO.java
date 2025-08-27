package com.example.taskmanager.dao;

import com.example.taskmanager.db.Database;
import com.example.taskmanager.models.Task;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TaskDAO {

    public static void addTask(Task task) {
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement("INSERT INTO tasks(name, difficulty) VALUES (?, ?)")) {
            ps.setString(1, task.getName());
            ps.setString(2, task.getDifficulty());
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    public static List<Task> getTasks() {
        List<Task> tasks = new ArrayList<>();
        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM tasks")) {
            while (rs.next()) {
                tasks.add(new Task(rs.getInt("id"), rs.getString("name"), rs.getString("difficulty")));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return tasks;
    }

    public static void completeTask(Task task) {
        try (Connection conn = Database.getConnection()) {
            PreparedStatement ps = conn.prepareStatement("INSERT INTO completed_tasks(name, difficulty) VALUES (?, ?)");
            ps.setString(1, task.getName());
            ps.setString(2, task.getDifficulty());
            ps.executeUpdate();

            ps = conn.prepareStatement("DELETE FROM tasks WHERE id=?");
            ps.setInt(1, task.getId());
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }
}
