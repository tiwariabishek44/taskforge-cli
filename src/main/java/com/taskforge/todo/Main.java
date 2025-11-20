package com.taskforge.todo;

import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        TaskForgeApp app = new TaskForgeApp();
        app.start();
    }

    // Helper to read user input safely
    public static String readLine() {
        return scanner.nextLine().trim();
    }

    public static int readInt() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Invalid number! Try again: ");
            }
        }
    }
}