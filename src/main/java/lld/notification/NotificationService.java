package lld.notification;

import java.util.*;
import java.util.concurrent.*;

public class NotificationService {
    private final Map<NotificationPriority, List<NotificationSender>> channelsByPriority;
    private final ExecutorService deliveryPool;

    public NotificationService() {
        this(4);
    }

    public NotificationService(int workerThreads) {
        this.channelsByPriority = new EnumMap<>(NotificationPriority.class);
        this.deliveryPool = Executors.newFixedThreadPool(workerThreads);
    }

    public void registerChannel(NotificationPriority minPriority, NotificationSender sender) {
        for (NotificationPriority p : NotificationPriority.values()) {
            if (p.ordinal() >= minPriority.ordinal()) {
                channelsByPriority.computeIfAbsent(p, k -> new ArrayList<>()).add(sender);
            }
        }
    }

    /** Synchronous send — backwards-compatible API. */
    public void send(Notification notification) {
        List<NotificationSender> senders = channelsByPriority.getOrDefault(
                notification.getPriority(), List.of());
        if (senders.isEmpty()) {
            System.out.println("No channels for priority: " + notification.getPriority());
            return;
        }
        System.out.println("Sending [" + notification.getPriority() + "]: " + notification.getSubject());
        for (NotificationSender sender : senders) {
            sender.send(notification);
        }
    }

    /** Fire-and-forget async send across all configured channels. */
    public List<Future<?>> sendAsync(Notification notification) {
        List<NotificationSender> senders = channelsByPriority.getOrDefault(
                notification.getPriority(), List.of());
        if (senders.isEmpty()) {
            System.out.println("No channels for priority: " + notification.getPriority());
            return List.of();
        }
        System.out.println("Async-sending [" + notification.getPriority() + "]: " + notification.getSubject());
        List<Future<?>> futures = new ArrayList<>(senders.size());
        for (NotificationSender sender : senders) {
            futures.add(deliveryPool.submit(() -> sender.send(notification)));
        }
        return futures;
    }

    public void shutdown() {
        deliveryPool.shutdown();
        try {
            if (!deliveryPool.awaitTermination(5, TimeUnit.SECONDS)) deliveryPool.shutdownNow();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            deliveryPool.shutdownNow();
        }
    }
}
