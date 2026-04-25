package lld.pubsub;

/**
 * PUB-SUB MESSAGING SYSTEM - Asked by: Google, LinkedIn, Uber
 *
 * APPROACH:
 * 1. MessageBroker (Singleton) manages topics
 * 2. Topics maintain subscriber lists and broadcast messages
 * 3. Subscriber interface - publishers don't know subscriber types
 * 4. CopyOnWriteArrayList for thread-safe subscriber iteration during publish
 *
 * KEY DESIGN DECISIONS:
 * - Observer pattern: Topic notifies all subscribers on publish
 * - Singleton broker: single point of topic management
 * - Message is immutable with timestamp
 * - ConcurrentHashMap for thread-safe topic registry
 * - CopyOnWriteArrayList allows safe iteration + modification
 *
 * EXTENSIBILITY: Add message filtering, async delivery, at-least-once delivery,
 * consumer groups, dead letter queues
 *
 * DESIGN PATTERNS: Observer, Singleton, Strategy (message filtering)
 */
public class Demo {
    public static void main(String[] args) {
        MessageBroker.resetInstance();
        MessageBroker broker = MessageBroker.getInstance();

        broker.createTopic("orders");
        broker.createTopic("payments");

        Subscriber orderService = new PrintSubscriber("OrderService");
        Subscriber emailService = new PrintSubscriber("EmailService");
        Subscriber analyticsService = new PrintSubscriber("AnalyticsService");

        broker.subscribe("orders", orderService);
        broker.subscribe("orders", emailService);
        broker.subscribe("orders", analyticsService);
        broker.subscribe("payments", emailService);

        System.out.println("\n--- Publishing to 'orders' ---");
        broker.publish("orders", new Message("New order #1001 created"));

        System.out.println("\n--- Publishing to 'payments' ---");
        broker.publish("payments", new Message("Payment received for order #1001"));

        broker.unsubscribe("orders", analyticsService);
        System.out.println("\n--- Publishing after unsubscribe ---");
        broker.publish("orders", new Message("Order #1002 created"));
    }
}
