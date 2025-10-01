package com.koppuradhai.astro;

import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

public class ScheduleManager {
    private static volatile ScheduleManager instance;
    private final List<Task> tasks = new ArrayList<>();
    private final List<TaskObserver> observers = new CopyOnWriteArrayList<>();

    private ScheduleManager() {}

    public static ScheduleManager getInstance() {
        if (instance == null) {
            synchronized (ScheduleManager.class) {
                if (instance == null) instance = new ScheduleManager();
            }
        }
        return instance;
    }

    public synchronized void addObserver(TaskObserver o) { observers.add(o); }
    public synchronized void removeObserver(TaskObserver o) { observers.remove(o); }

    public synchronized boolean addTask(Task t) {
        for (Task existing : tasks) {
            if (t.overlaps(existing)) {
                for (TaskObserver o : observers) o.onConflict(t, existing);
                return false;
            }
        }
        tasks.add(t);
        Collections.sort(tasks);
        for (TaskObserver o : observers) o.onTaskAdded(t);
        return true;
    }

    public synchronized boolean removeTask(String description) {
        Iterator<Task> it = tasks.iterator();
        while (it.hasNext()) {
            Task t = it.next();
            if (t.getDescription().equalsIgnoreCase(description)) {
                it.remove();
                for (TaskObserver o : observers) o.onTaskRemoved(t);
                return true;
            }
        }
        return false;
    }

    public synchronized List<Task> getTasks() { return new ArrayList<>(tasks); }

    public synchronized Optional<Task> findByDescription(String desc) {
        return tasks.stream().filter(t -> t.getDescription().equalsIgnoreCase(desc)).findFirst();
    }

    public synchronized List<Task> getByPriority(Task.Priority p) {
        var list = new ArrayList<Task>();
        for (Task t : tasks) if (t.getPriority() == p) list.add(t);
        return list;
    }
}
