package com.taskforge.todo.service;

import com.taskforge.todo.exception.TaskNotFoundException;
import com.taskforge.todo.model.Task;
import com.taskforge.todo.repository.TaskRepository;

import java.util.List;

public class TaskService {
    private final TaskRepository repo = new TaskRepository();

    public TaskService() {
        repo.loadFromFile();
    }

    public Task createTask(String title, String description) {
        Task newTask = new Task(0, title, description.isBlank() ? "" : description, false, null, null);
        return repo.save(newTask);
    }

    public void listTasks() {
        List<Task> all = repo.findAll();
        if (all.isEmpty()) {
            System.out.println("No tasks yet king 👑 Start adding!");
            return;
        }
        System.out.println("\n🔥 Your Tasks (" + all.size() + ") 🔥\n");
        all.forEach(System.out::print);
    }

    public boolean toggleComplete(long id) {
        return updateTask(id, null, null, null);
    }

    public boolean updateTask(long id, String newTitle, String newDesc) {
        return updateTask(id, newTitle, newDesc, null);
    }

    private boolean updateTask(long id, String newTitle, String newDesc, Boolean toggleComplete) {
        List<Task> all = new java.util.ArrayList<>(repo.findAll());
        boolean found = false;
        for (Task t : all) {
            if (t.id() == id) {
                String title = newTitle == null ? t.title() : (newTitle.isBlank() ? t.title() : newTitle);
                String desc = newDesc == null ? t.description() : (newDesc.isBlank() ? t.description() : newDesc);
                boolean completed = toggleComplete != null ? !t.completed() : t.completed();

                repo.save(new Task(id, title, desc, completed, t.createdAt(), null));
                found = true;
                break;
            }
        }
        return found;
    }

    public boolean deleteTask(long id) {
        List<Task> before = repo.findAll();
        repo.deleteById(id);
        return before.size() > repo.findAll().size();
    }

    public void saveTasks() {
        repo.saveToFile();
    }

    public void loadTasks() {
        // already loaded in constructor
    }
}