package lld.taskscheduler;

import java.time.LocalDateTime;

public class Task implements Comparable<Task> {
    private final String id;
    private final String name;
    private final int priority; // higher = more urgent
    private final LocalDateTime scheduledTime;
    private final Runnable action;
    private TaskStatus status;

    public Task(String id, String name, int priority, LocalDateTime scheduledTime, Runnable action) {
        this.id = id;
        this.name = name;
        this.priority = priority;
        this.scheduledTime = scheduledTime;
        this.action = action;
        this.status = TaskStatus.PENDING;
    }

    public void execute() {
        status = TaskStatus.RUNNING;
        try {
            action.run();
            status = TaskStatus.COMPLETED;
        } catch (Exception e) {
            status = TaskStatus.FAILED;
            System.out.println("Task " + name + " failed: " + e.getMessage());
        }
    }

    public void markCancelled() { this.status = TaskStatus.CANCELLED; }

    @Override
    public int compareTo(Task other) {
        // First by scheduled time, then by priority (higher first)
        int timeCompare = this.scheduledTime.compareTo(other.scheduledTime);
        if (timeCompare != 0) return timeCompare;
        return Integer.compare(other.priority, this.priority);
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public int getPriority() { return priority; }
    public LocalDateTime getScheduledTime() { return scheduledTime; }
    public TaskStatus getStatus() { return status; }
}
