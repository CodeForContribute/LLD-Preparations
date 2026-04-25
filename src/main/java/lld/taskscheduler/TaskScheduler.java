package lld.taskscheduler;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.*;

/**
 * Time-based task scheduler backed by a ScheduledThreadPoolExecutor.
 *
 * - schedule(): honors the task's scheduledTime (runs when the clock reaches it)
 * - executePending(): runs all currently-due tasks inline (legacy manual pump,
 *   kept so the original Demo still works)
 * - runUntilIdle(): blocks until all submitted tasks complete or timeout
 * - shutdown(): gracefully tears down the executor
 */
public class TaskScheduler {
    private final ScheduledExecutorService executor;
    private final PriorityBlockingQueue<Task> pendingQueue;
    private final Map<String, Task> taskMap;
    private final Map<String, ScheduledFuture<?>> futures;
    private final int maxConcurrent;

    public TaskScheduler(int maxConcurrent) {
        this.executor = Executors.newScheduledThreadPool(maxConcurrent);
        this.pendingQueue = new PriorityBlockingQueue<>();
        this.taskMap = new ConcurrentHashMap<>();
        this.futures = new ConcurrentHashMap<>();
        this.maxConcurrent = maxConcurrent;
    }

    /** Queue a task and schedule its execution at its scheduledTime. */
    public void scheduleTask(Task task) {
        pendingQueue.add(task);
        taskMap.put(task.getId(), task);

        long delayMillis = Math.max(0,
                Duration.between(LocalDateTime.now(), task.getScheduledTime()).toMillis());
        ScheduledFuture<?> future = executor.schedule(() -> {
            if (task.getStatus() == TaskStatus.PENDING) {
                pendingQueue.remove(task);
                task.execute();
            }
        }, delayMillis, TimeUnit.MILLISECONDS);
        futures.put(task.getId(), future);

        System.out.println("Scheduled: " + task.getName()
                + " (priority: " + task.getPriority()
                + ", time: " + task.getScheduledTime()
                + ", delay: " + delayMillis + "ms)");
    }

    public void cancelTask(String taskId) {
        Task task = taskMap.get(taskId);
        if (task != null && task.getStatus() == TaskStatus.PENDING) {
            ScheduledFuture<?> future = futures.remove(taskId);
            if (future != null) future.cancel(false);
            pendingQueue.remove(task);
            task.markCancelled();
            System.out.println("Cancelled: " + task.getName());
        }
    }

    /** Run all tasks whose scheduled time has passed, up to maxConcurrent. */
    public void executePending() {
        System.out.println("\n--- Executing due tasks (max " + maxConcurrent + " concurrent) ---");
        LocalDateTime now = LocalDateTime.now();
        int executed = 0;
        while (!pendingQueue.isEmpty() && executed < maxConcurrent) {
            Task head = pendingQueue.peek();
            if (head.getScheduledTime().isAfter(now)) break;
            pendingQueue.poll();
            ScheduledFuture<?> f = futures.remove(head.getId());
            if (f != null) f.cancel(false);
            if (head.getStatus() != TaskStatus.PENDING) continue;
            System.out.print("Executing: " + head.getName() + " ... ");
            head.execute();
            System.out.println(head.getStatus());
            executed++;
        }
        System.out.println("Remaining in queue: " + pendingQueue.size());
    }

    /** Block until every scheduled task has reached a terminal state, or timeout. */
    public void runUntilIdle(long timeoutMillis) throws InterruptedException {
        long deadline = System.currentTimeMillis() + timeoutMillis;
        while (System.currentTimeMillis() < deadline) {
            boolean allDone = taskMap.values().stream().allMatch(t ->
                    t.getStatus() == TaskStatus.COMPLETED
                            || t.getStatus() == TaskStatus.FAILED
                            || t.getStatus() == TaskStatus.CANCELLED);
            if (allDone) return;
            Thread.sleep(20);
        }
    }

    public void showStatus() {
        System.out.println("\n--- All Tasks ---");
        taskMap.values().forEach(t ->
                System.out.println(t.getName() + " [" + t.getStatus() + "] priority=" + t.getPriority()));
    }

    public void shutdown() {
        executor.shutdownNow();
    }
}
