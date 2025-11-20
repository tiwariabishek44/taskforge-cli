package com.taskforge.todo.model;

public sealed interface TaskStatus permits TaskStatus.Pending, TaskStatus.Completed {
    record Pending() implements TaskStatus {}
    record Completed() implements TaskStatus {}
}