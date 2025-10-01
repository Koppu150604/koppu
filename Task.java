package com.koppuradhai.astro;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

public class Task implements Comparable<Task> {
    private final String description;
    private final LocalTime start;
    private final LocalTime end;
    private final Priority priority;
    private boolean completed;

    public enum Priority { LOW, MEDIUM, HIGH }

    public Task(String description, LocalTime start, LocalTime end, Priority priority) {
        if (end.isBefore(start) || end.equals(start)) throw new IllegalArgumentException("End time must be after start time");
        this.description = Objects.requireNonNull(description);
        this.start = start;
        this.end = end;
        this.priority = priority;
        this.completed = false;
    }

    public String getDescription() { return description; }
    public LocalTime getStart() { return start; }
    public LocalTime getEnd() { return end; }
    public Priority getPriority() { return priority; }
    public boolean isCompleted() { return completed; }
    public void setCompleted(boolean c) { this.completed = c; }

    @Override
    public int compareTo(Task o) { return this.start.compareTo(o.start); }

    @Override
    public String toString() {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("HH:mm");
        return String.format("%s - %s: %s [%s]%s", start.format(f), end.format(f), description, priority, completed ? " (Done)" : "");
    }

    public boolean overlaps(Task other) {
        return this.start.isBefore(other.end) && other.start.isBefore(this.end);
    }
}
