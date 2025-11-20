package com.taskforge.todo;

import com.taskforge.todo.model.Task;
import com.taskforge.todo.service.TaskService;

public class TaskForgeApp {
    private final TaskService taskService;

    public TaskForgeApp() {
        this.taskService = new TaskService();
    }

    public void start() {
        System.out.println("""
                🔥 TASKFORGE-CLI 👑
                Nepal's most over-engineered Todo CLI (Java 21 Edition)
                """);

        // Load existing tasks from file (or create empty list)
        taskService.loadTasks();

        while (true) {
            showMenu();
            int choice = Main.readInt();

            switch (choice) {
                case 1 -> addTask();
                case 2 -> listTasks();
                case 3 -> toggleTaskComplete();
                case 4 -> deleteTask();
                case 5 -> editTask();
                case 6 -> {
                    taskService.saveTasks();
                    System.out.println("Tasks saved. See you, king 👑");
                    return;
                }
                default -> System.out.println("Invalid option bro! Choose 1-6");
            }
        }
    }

    private void showMenu() {
        System.out.println("\n" + "=".repeat(40));
        System.out.println("""
                1 → Add new task
                2 → List all tasks
                3 → Toggle complete
                4 → Delete task
                5 → Edit task
                6 → Save & Exit
                """);
        System.out.print("Choose action: ");
    }

    private void addTask() {
        System.out.print("Task title: ");
        String title = Main.readLine();
        if (title.isBlank()) {
            System.out.println("Title cannot be empty bro!");
            return;
        }
        System.out.print("Description (optional): ");
        String description = Main.readLine();

        Task newTask = taskService.createTask(title, description);
        System.out.printf("Task created → ID: %d 🔥%n", newTask.id());
    }

    private void listTasks() {
        taskService.listTasks();
    }

    private void toggleTaskComplete() {
        System.out.print("Enter task ID to toggle: ");
        int id = Main.readInt();
        boolean success = taskService.toggleComplete(id);
        System.out.println(success ? "Status updated 👑" : "Task not found bro!");
    }

    private void deleteTask() {
        System.out.print("Enter task ID to delete: ");
        int id = Main.readInt();
        boolean success = taskService.deleteTask(id);
        System.out.println(success ? "Task deleted forever 🔥" : "Task not found king");
    }

    private void editTask() {
        System.out.print("Enter task ID to edit: ");
        int id = Main.readInt();
        System.out.print("New title (leave empty to keep): ");
        String title = Main.readLine();
        System.out.print("New description (leave empty to keep): ");
        String desc = Main.readLine();

        boolean success = taskService.updateTask(id, title.isBlank() ? null : title, desc.isBlank() ? null : desc);
        System.out.println(success ? "Task updated like a beast 👑" : "Task not found bro");
    }
}