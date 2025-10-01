package com.koppuradhai.astro;

import java.time.LocalTime;

public class TaskFactory {
    public static Task create(String description, String startStr, String endStr, String priorityStr) {
        try {
            LocalTime start = LocalTime.parse(startStr);
            LocalTime end = LocalTime.parse(endStr);
            Task.Priority p = Task.Priority.valueOf(priorityStr.toUpperCase());
            return new Task(description, start, end, p);
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid input when creating Task: " + e.getMessage(), e);
        }
    }
}
