package lld.taskscheduler;

import java.time.LocalDateTime;

/**
 * TASK SCHEDULER - Asked by: Microsoft, Amazon, Google
 *
 * APPROACH:
 * 1. PriorityBlockingQueue orders tasks by scheduled time, then priority
 * 2. ScheduledExecutorService fires each task at its scheduledTime
 * 3. Task wraps a Runnable with metadata (priority, schedule time, status)
 * 4. Tasks can be cancelled before execution; cancelling a scheduled future too
 *
 * KEY DESIGN DECISIONS:
 * - Comparable<Task> defines natural ordering (time + priority)
 * - ScheduledExecutorService handles real time-based dispatch
 * - executePending() retained for synchronous drain/tests
 * - Status tracking: PENDING -> RUNNING -> COMPLETED/FAILED/CANCELLED
 *
 * DESIGN PATTERNS: Strategy (scheduling algorithms), Observer (completion callbacks)
 */
public class Demo {
    public static void main(String[] args) throws InterruptedException {
        TaskScheduler scheduler = new TaskScheduler(3);

        LocalDateTime now = LocalDateTime.now();
        scheduler.scheduleTask(new Task("T1", "Send emails", 5, now.plusNanos(200_000_000L),
                () -> System.out.println("    [T1] Emails sent!")));
        scheduler.scheduleTask(new Task("T2", "Generate report", 8, now,
                () -> System.out.println("    [T2] Report generated!")));
        scheduler.scheduleTask(new Task("T3", "Backup database", 10, now,
                () -> System.out.println("    [T3] Backup complete!")));
        scheduler.scheduleTask(new Task("T4", "Clean temp files", 2, now.plusMinutes(5),
                () -> System.out.println("    [T4] Cleaned!")));
        scheduler.scheduleTask(new Task("T5", "Failing task", 7, now,
                () -> { throw new RuntimeException("Disk full"); }));

        scheduler.cancelTask("T4");

        // Let real time-based scheduling fire due tasks (T2, T3, T5 immediately; T1 after 200ms).
        scheduler.runUntilIdle(2000);

        scheduler.showStatus();
        scheduler.shutdown();
    }
}
