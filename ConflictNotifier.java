package com.koppuradhai.astro;

public class ConflictNotifier implements TaskObserver {
    @Override
    public void onConflict(Task newTask, Task conflictingWith) {
        System.out.println("ERROR: Task conflicts with existing task \"" + conflictingWith.getDescription() + "\"");
    }
    @Override
    public void onTaskAdded(Task task) {
        System.out.println("LOG: Task added: " + task);
    }
    @Override
    public void onTaskRemoved(Task task) {
        System.out.println("LOG: Task removed: " + task.getDescription());
    }
}
