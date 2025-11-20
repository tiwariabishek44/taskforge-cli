package com.taskforge.todo.repository;

import com.taskforge.todo.model.Task;
import com.taskforge.todo.util.DateTimeUtil;
import com.taskforge.todo.util.JsonMapper;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

public class TaskRepository {
    private final List<Task> tasks = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);
    private final Path filePath = Path.of("data/tasks.json");

    public Task save(Task task) {
        Task toSave = task.id() == 0
                ? new Task(idGenerator.getAndIncrement(), task.title(), task.description(), task.completed(), DateTimeUtil.now(), DateTimeUtil.now())
                : new Task(task.id(), task.title(), task.description(), task.completed(), task.createdAt(), DateTimeUtil.now());

        tasks.removeIf(t -> t.id() == toSave.id());
        tasks.add(toSave);
        return toSave;
    }

    public List<Task> findAll() {
        return List.copyOf(tasks);
    }

    public void deleteById(long id) {
        tasks.removeIf(t -> t.id() == id);
    }

    // Persistence
    public void loadFromFile() {
        if (!Files.exists(filePath)) {
            try {
                createEmptyFile();
            } catch (IOException e) {
                System.out.println("First-time setup failed, but we'll survive bro!");
            }
            return;
        }

        try {
            String content = Files.readString(filePath);
            if (content.trim().isEmpty() || content.equals("[]")) return;

            // Super simple manual parser — just to recover the highest ID
            long maxId = 0;
            for (String line : content.lines().toList()) {
                if (line.contains("\"id\"")) {
                    try {
                        String idStr = line.trim().split(":")[1].replace(",", "").trim();
                        maxId = Math.max(maxId, Long.parseLong(idStr));
                    } catch (Exception ignored) {}
                }
            }
            idGenerator.set(maxId + 1);

        } catch (Exception e) {
            System.out.println("Could not load tasks.json — starting with empty list king 👑");
        }
    }

    private void createEmptyFile() throws IOException {
        Files.createDirectories(filePath.getParent());
        Files.writeString(filePath, "[]");
    }

    public void saveToFile() {
        try {
            Files.createDirectories(filePath.getParent());
            Files.writeString(filePath, JsonMapper.toJson(tasks));
        } catch (IOException e) {
            System.out.println("Failed to save tasks.json bro!");
        }
    }


}