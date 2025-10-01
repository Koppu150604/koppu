package com.koppuradhai.astro;

import java.util.List;
import java.util.Scanner;

public class AstronautSchedule {
    private static final ScheduleManager mgr = ScheduleManager.getInstance();
    private static final ConflictNotifier notifier = new ConflictNotifier();

    static {
        mgr.addObserver(notifier);
    }

    public static void main(String[] args) {
        System.out.println("Astronaut Daily Schedule Organizer");
        System.out.println("Commands: add | remove | view | edit | complete | viewbypriority | exit");
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print("> ");
            String line = sc.nextLine();
            if (line == null) break;
            String cmd = line.trim().toLowerCase();
            try {
                switch (cmd) {
                    case "add":
                        System.out.println("Enter: Description;HH:mm;HH:mm;Priority(LOW|MEDIUM|HIGH)");
                        String payload = sc.nextLine();
                        String[] p = payload.split(";");
                        if (p.length < 4) { System.out.println("Invalid input."); break; }
                        Task t = TaskFactory.create(p[0].trim(), p[1].trim(), p[2].trim(), p[3].trim());
                        boolean added = mgr.addTask(t);
                        if (added) System.out.println("Task added successfully.");
                        break;
                    case "remove":
                        System.out.println("Enter description to remove:");
                        String desc = sc.nextLine();
                        boolean removed = mgr.removeTask(desc.trim());
                        System.out.println(removed ? "Task removed successfully." : "Error: Task not found.");
                        break;
                    case "view":
                        List<Task> tasks = mgr.getTasks();
                        if (tasks.isEmpty()) System.out.println("No tasks scheduled for the day.");
                        else tasks.forEach(System.out::println);
                        break;
                    case "edit":
                        System.out.println("Enter existing description to edit:");
                        String old = sc.nextLine().trim();
                        var opt = mgr.findByDescription(old);
                        if (opt.isEmpty()) { System.out.println("Task not found."); break; }
                        Task existing = opt.get();
                        System.out.println("Enter new Description;start;end;Priority");
                        String newpay = sc.nextLine();
                        String[] np = newpay.split(";");
                        if (np.length < 4) { System.out.println("Invalid input."); break; }
                        mgr.removeTask(existing.getDescription());
                        Task newTask = TaskFactory.create(np[0].trim(), np[1].trim(), np[2].trim(), np[3].trim());
                        if (!mgr.addTask(newTask)) {
                            mgr.addTask(existing);
                            System.out.println("Edit failed due to conflict; original restored.");
                        } else System.out.println("Task edited.");
                        break;
                    case "complete":
                        System.out.println("Enter description to mark complete:");
                        String d = sc.nextLine().trim();
                        var f = mgr.findByDescription(d);
                        if (f.isPresent()) {
                            f.get().setCompleted(true);
                            System.out.println("Task marked completed.");
                        } else System.out.println("Task not found.");
                        break;
                    case "viewbypriority":
                        System.out.println("Enter priority (LOW|MEDIUM|HIGH):");
                        String pr = sc.nextLine().trim();
                        try {
                            Task.Priority pty = Task.Priority.valueOf(pr.toUpperCase());
                            var list = mgr.getByPriority(pty);
                            if (list.isEmpty()) System.out.println("No tasks with priority " + pty);
                            else list.forEach(System.out::println);
                        } catch (IllegalArgumentException ex) {
                            System.out.println("Invalid priority.");
                        }
                        break;
                    case "exit":
                        System.out.println("Bye.");
                        sc.close();
                        return;
                    default:
                        System.out.println("Unknown command.");
                }
            } catch (Exception ex) {
                System.out.println("ERROR: " + ex.getMessage());
            }
        }
    }
}
