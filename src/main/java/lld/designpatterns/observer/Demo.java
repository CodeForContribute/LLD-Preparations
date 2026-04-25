package lld.designpatterns.observer;

/**
 * ═══════════════════════════════════════════════════════════════
 *                    OBSERVER PATTERN
 * ═══════════════════════════════════════════════════════════════
 *
 * DEFINITION:
 *   Defines a one-to-many dependency between objects so that when
 *   one object changes state, all its dependents are notified
 *   and updated automatically.
 *
 * ALSO KNOWN AS: Publish-Subscribe, Event-Listener
 *
 * IDENTIFICATION IN INTERVIEWS:
 *   - "Notify when X happens" (order placed, status change)
 *   - "Multiple services need to react to the same event"
 *   - "Send email/SMS/push when..."
 *   - "Decouple the publisher from subscribers"
 *
 * STRUCTURE:
 *   1. EventListener (Observer)     → interface with onEvent()
 *   2. Concrete Listeners           → EmailListener, SMSListener, etc.
 *   3. EventManager (Subject)       → manages subscriptions + notifications
 *   4. Publisher                     → fires events via EventManager
 *
 * BENEFITS:
 *   ✓ Loose coupling: publisher doesn't know about subscribers
 *   ✓ Open/Closed: add new listeners without changing publisher
 *   ✓ Runtime flexibility: subscribe/unsubscribe dynamically
 *
 * TRADE-OFFS:
 *   ✗ Subscribers notified in unpredictable order
 *   ✗ Memory leaks if subscribers not unsubscribed
 *   ✗ Can cause cascading updates
 *
 * LLD PROBLEMS THAT USE THIS:
 *   - Pub-Sub messaging system
 *   - Notification system
 *   - Order status tracking
 *   - Stock price alerts
 *   - Chat room messages
 */
public class Demo {
    public static void main(String[] args) {
        OrderService orderService = new OrderService();

        // Create listeners
        EventListener emailListener = new EmailNotificationListener("alice@gmail.com");
        EventListener smsListener = new SMSNotificationListener("+1-555-0123");
        EventListener analyticsListener = new AnalyticsListener();

        // ── Subscribe to specific events ──
        // Email gets ALL events
        orderService.events.subscribe("ORDER_PLACED", emailListener);
        orderService.events.subscribe("ORDER_SHIPPED", emailListener);
        orderService.events.subscribe("ORDER_DELIVERED", emailListener);
        orderService.events.subscribe("ORDER_CANCELLED", emailListener);

        // SMS only for shipped and delivered (no spam!)
        orderService.events.subscribe("ORDER_SHIPPED", smsListener);
        orderService.events.subscribe("ORDER_DELIVERED", smsListener);

        // Analytics tracks everything
        orderService.events.subscribe("ORDER_PLACED", analyticsListener);
        orderService.events.subscribe("ORDER_SHIPPED", analyticsListener);
        orderService.events.subscribe("ORDER_DELIVERED", analyticsListener);
        orderService.events.subscribe("ORDER_CANCELLED", analyticsListener);

        // ── Simulate order lifecycle ──
        orderService.placeOrder("ORD-001", "Laptop", 999.99);
        orderService.shipOrder("ORD-001");
        orderService.deliverOrder("ORD-001");

        // Unsubscribe SMS, then cancel another order
        orderService.events.unsubscribe("ORDER_CANCELLED", smsListener);
        orderService.cancelOrder("ORD-002");

        /*
         * KEY TAKEAWAYS:
         * 1. OrderService NEVER imports EmailListener, SMSListener, etc.
         * 2. Adding a PushNotificationListener: 1 new class, subscribe it, DONE
         * 3. Each listener subscribes only to events it cares about
         * 4. Unsubscribe at runtime (e.g., user turns off SMS notifications)
         */
    }
}
