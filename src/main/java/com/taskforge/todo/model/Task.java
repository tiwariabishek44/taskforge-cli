package com.taskforge.todo.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public record Task(
        long id,
        String title,
        String description,
        boolean completed,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Override
    public String toString() {
        return String.format(
                "ID: %d | %s | Completed: %s | Created: %s%n    Title: %s%n    Desc : %s%n",
                id,
                completed ? "✅" : "❌",
                completed ? "Yes" : "No ",
                createdAt.format(FORMATTER),
                title,
                description.isBlank() ? "(no description)" : description
        );
    }
}