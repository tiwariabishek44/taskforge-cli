package com.taskforge.todo.util;

import com.taskforge.todo.model.Task;

import java.util.List;

public final class JsonMapper {
    private JsonMapper() {}

    public static String toJson(List<Task> tasks) {
        if (tasks.isEmpty()) return "[]";

        StringBuilder sb = new StringBuilder("[\n");
        for (int i = 0; i < tasks.size(); i++) {
            Task t = tasks.get(i);
            sb.append("  {\n")
                    .append("    \"id\": ").append(t.id()).append(",\n")
                    .append("    \"title\": \"").append(escape(t.title())).append("\",\n")
                    .append("    \"description\": \"").append(escape(t.description())).append("\",\n")
                    .append("    \"completed\": ").append(t.completed()).append(",\n")
                    .append("    \"createdAt\": \"").append(t.createdAt()).append("\",\n")
                    .append("    \"updatedAt\": \"").append(t.updatedAt()).append("\"\n")
                    .append("  }");
            if (i < tasks.size() - 1) sb.append(",");
            sb.append("\n");
        }
        sb.append("]");
        return sb.toString();
    }

    public static String escape(String s) {
        return s.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r");
    }
}