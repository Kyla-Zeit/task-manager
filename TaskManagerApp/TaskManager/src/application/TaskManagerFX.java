package application;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class TaskManagerFX extends Application 
{
    private ListView<Task> taskListView;
    private TextField taskDescriptionField;
    private DatePicker datePicker;
    private Spinner<Integer> hourSpinner;
    private Spinner<Integer> minuteSpinner;
    private TaskList taskList;

    public static void main(String[] args) 
    {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Task Manager");

        // Create UI components
        taskListView = new ListView<>();
        taskDescriptionField = new TextField();
        datePicker = new DatePicker();
        hourSpinner = createSpinner(0, 23, 0); // Hours: 0-23
        minuteSpinner = createSpinner(0, 59, 0); // Minutes: 0-59
        Button addButton = new Button("Add Task");
        Button markCompletedButton = new Button("Mark as Completed");

        // Create the TaskList instance
        taskList = new TaskList();

        // Set actions for buttons
        addButton.setOnAction(event -> addTask());
        markCompletedButton.setOnAction(event -> markTaskAsCompleted());

        // Create the layout
        VBox vbox = new VBox(10);
        vbox.setPadding(new Insets(10, 10, 10, 10));
        vbox.getChildren().addAll(
                new Label("Task Description:"),
                taskDescriptionField,
                new Label("Due Date:"),
                datePicker,
                new Label("Due Time:"),
                new HBox(hourSpinner, new Label(":"), minuteSpinner),
                addButton,
                new Separator(),
                new Label("Task List:"),
                taskListView,
                markCompletedButton
        );

        // Set up the main scene
        Scene scene = new Scene(vbox, 400, 500);
        primaryStage.setScene(scene);

        // Set up the stage
        primaryStage.show();
    }

    private Spinner<Integer> createSpinner(int min, int max, int initialValue) {
        Spinner<Integer> spinner = new Spinner<>(min, max, initialValue);
        spinner.setEditable(true);
        return spinner;
    }

    private void addTask() {
        String description = taskDescriptionField.getText().trim();
        LocalDate dueDate = datePicker.getValue();
        Integer hour = hourSpinner.getValue();
        Integer minute = minuteSpinner.getValue();

        if (hour == null || minute == null) {
            return;
        }
        LocalTime dueTime = LocalTime.of(hour, minute);

        if (!description.isEmpty() && dueDate != null) {
            LocalDateTime dueDateTime = LocalDateTime.of(dueDate, dueTime);
            Task task = new Task(description, dueDateTime);
            taskList.addTask(task);
            taskListView.getItems().add(task);
            taskDescriptionField.clear();
            datePicker.setValue(null);
            hourSpinner.getValueFactory().setValue(0);
            minuteSpinner.getValueFactory().setValue(0);
        }
    }

    private void markTaskAsCompleted() {
        Task selectedTask = taskListView.getSelectionModel().getSelectedItem();
        if (selectedTask != null) {
            selectedTask.setCompleted(true);
            taskListView.refresh(); // Update the ListView
        }
    }

    // Define the Task class
    private static class Task {
        private String description;
        private LocalDateTime dueDateTime;
        private boolean completed;

        public Task(String description, LocalDateTime dueDateTime) {
            this.description = description;
            this.dueDateTime = dueDateTime;
            this.completed = false;
        }

        public String getDescription() {
            return description;
        }

        public LocalDateTime getDueDateTime() {
            return dueDateTime;
        }

        public boolean isCompleted() {
            return completed;
        }

        public void setCompleted(boolean completed) {
            this.completed = completed;
        }

        @Override
        public String toString() {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
            String formattedDueDateTime = dueDateTime.format(formatter);
            return description + " - Due: " + formattedDueDateTime + " - " +
                    (completed ? "Completed" : "Pending");
        }
    }

    // Define the TaskList class to manage tasks
    private static class TaskList {
        private java.util.List<Task> tasks;

        public TaskList() {
            this.tasks = new java.util.ArrayList<>();
        }

        public void addTask(Task task) {
            tasks.add(task);
        }
    }
}
