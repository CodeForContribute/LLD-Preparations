package lld.designpatternsCopy.factoryCopy;

/**
 * ═══════════════════════════════════════════════════════════════
 * FACTORY PATTERN
 * ═══════════════════════════════════════════════════════════════
 * <p>
 * DEFINITION:
 * Creates objects without exposing creation logic to the client.
 * The client works with the product through a common interface.
 * <p>
 * WHEN TO USE IN LLD:
 * - Multiple related types with a common interface
 * - Object creation has complex logic or configuration
 * - Type of object determined at runtime
 * <p>
 * LLD EXAMPLES:
 * - Notification: Email/SMS/Push based on priority
 * - Vehicle: Car/Truck/Bike based on type
 * - Database: MySQL/Postgres/MongoDB connection
 * - Document: PDF/Word/Excel based on format
 * <p>
 * BENEFITS:
 * ✓ Centralized creation logic (single place to modify)
 * ✓ Client code doesn't depend on concrete classes
 * ✓ Easy to add new types
 * <p>
 * TYPES OF FACTORY:
 * 1. Simple Factory: static method (most common in LLD)
 * 2. Factory Method: abstract method, subclass decides
 * 3. Abstract Factory: family of related products
 */
public class Demo {
    public static void main(String[] args) {
        System.out.println(" ==== Simple Factory ====");
        Notification email = NotificationFactory.create("EMAIL");
        Notification sms = NotificationFactory.create("SMS");
        Notification push = NotificationFactory.create("PUSH");

        email.send("alice@gmail.com", "Welcome!");
        sms.send("+1-555-0123", "Your OTP is 123456");
        push.send("device_token_123", "New message from Bob");

        System.out.println("\n═══ Factory with Business Logic ═══");
        // Client doesn't decide notification type - factory does based on priority
        Notification lowPriority = NotificationFactory.createForPriority("LOW");
        Notification highPriority = NotificationFactory.createForPriority("HIGH");

        lowPriority.send("user1", "Weekly newsletter");   // EMAIL
        highPriority.send("user1", "Account compromised!"); // SMS

    }
}
