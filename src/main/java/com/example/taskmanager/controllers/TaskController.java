package com.example.taskmanager.controllers;

import com.example.taskmanager.dao.TaskDAO;
import com.example.taskmanager.models.Task;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;

import java.net.URL;

public class TaskController {
    @FXML private TextField taskNameField;
    @FXML private ChoiceBox<String> difficultyChoice;
    @FXML private ListView<HBox> taskList;
    @FXML private ImageView logoView;

    private final ObservableList<HBox> taskItems = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        taskList.setItems(taskItems);

        difficultyChoice.getItems().setAll("Easy", "Medium", "Hard");
        difficultyChoice.getSelectionModel().selectFirst();

        // Load logo from resources/images/logo.png if present
        try {
            URL url = getClass().getResource("/images/logo.png");
            if (url != null) {
                logoView.setImage(new Image(url.toExternalForm(), true));
            } else {
                Tooltip.install(logoView, new Tooltip("Add images/logo.png"));
            }
        } catch (Exception ignored) {}

        loadTasks();
    }

    private void loadTasks() {
        taskItems.clear();
        for (Task t : TaskDAO.getTasks()) {
            addTaskToList(t);
        }
    }

    @FXML
    private void handleAddTask() {
        String name = taskNameField.getText() == null ? "" : taskNameField.getText().trim();
        String difficulty = difficultyChoice.getValue();
        if (name.isEmpty() || difficulty == null) {
            new Alert(Alert.AlertType.INFORMATION, "Please enter a task name and choose difficulty.").showAndWait();
            return;
        }
        Task t = new Task(name, difficulty);
        TaskDAO.addTask(t);
        taskNameField.clear();
        loadTasks();
    }

    private void addTaskToList(Task task) {
        Label label = new Label(task.getName() + " (" + task.getDifficulty() + ")");
        Button doneButton = new Button("Done");
        doneButton.setOnAction(e -> {
            TaskDAO.completeTask(task);
            loadTasks();
        });
        HBox row = new HBox(10, label, doneButton);
        taskItems.add(row);
    }
}
