package com.koppuradhai.astro;

public interface TaskObserver {
    void onConflict(Task newTask, Task conflictingWith);
    void onTaskAdded(Task task);
    void onTaskRemoved(Task task);
}
