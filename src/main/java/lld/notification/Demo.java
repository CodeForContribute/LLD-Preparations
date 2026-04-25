package lld.notification;

/**
 * NOTIFICATION SYSTEM - Asked by: Amazon, Google, Meta, Uber
 *
 * APPROACH:
 * 1. Multiple channels: Email, SMS, Push - all implement NotificationSender
 * 2. DECORATOR PATTERN: wrap senders with Logging, Retry, RateLimit decorators
 * 3. Priority-based routing: URGENT -> all channels, LOW -> email only
 * 4. NotificationService dispatches to appropriate channels based on priority
 *
 * KEY DESIGN DECISIONS:
 * - Decorator pattern for cross-cutting concerns (logging, retry)
 * - Decorators are composable: LoggingDecorator(RetryDecorator(EmailSender))
 * - Priority-based channel mapping: higher priority = more channels
 * - Each sender is independent and can be decorated differently
 *
 * DEMONSTRATES: Decorator Pattern (the key missing pattern!)
 *
 * DESIGN PATTERNS: Decorator, Strategy (channel selection), Observer
 */
public class Demo {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        // Plain email for LOW+
        service.registerChannel(NotificationPriority.LOW, new EmailSender());

        // Logged + retried push for MEDIUM+
        NotificationSender loggedPush = new LoggingDecorator(new PushSender());
        service.registerChannel(NotificationPriority.MEDIUM, loggedPush);

        // Logged + retried SMS for URGENT only
        NotificationSender retriedSms = new RetryDecorator(
                new LoggingDecorator(new SmsSender()), 3);
        service.registerChannel(NotificationPriority.URGENT, retriedSms);

        System.out.println("=== LOW priority (email only) ===");
        service.send(new Notification("user1", "Weekly digest", "Your weekly summary", NotificationPriority.LOW));

        System.out.println("\n=== MEDIUM priority (email + push) ===");
        service.send(new Notification("user1", "New follower", "Bob followed you", NotificationPriority.MEDIUM));

        System.out.println("\n=== URGENT priority (email + push + SMS) ===");
        service.send(new Notification("user1", "Security Alert", "New login from unknown device", NotificationPriority.URGENT));

        System.out.println("\n=== Async send (returns immediately; workers deliver in parallel) ===");
        var futures = service.sendAsync(new Notification("user1", "Deal of the day",
                "20% off all items", NotificationPriority.MEDIUM));
        futures.forEach(f -> { try { f.get(); } catch (Exception ignored) {} });
        service.shutdown();
    }
}
