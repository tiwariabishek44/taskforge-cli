package com.taskforge.todo.exception;

public class DataCorruptedException extends RuntimeException {
    public DataCorruptedException(String message) {
        super("Data corrupted: " + message);
    }
}