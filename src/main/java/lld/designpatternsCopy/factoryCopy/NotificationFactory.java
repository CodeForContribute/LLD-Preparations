package lld.designpatternsCopy.factoryCopy;

/*
 * The Factory : Centralizes object creation logic
 * SIMPLE FACTORY: static method with switch/if( shown here)
 * FACTORY METHOD: abstract method in base class, subclasses decide what to create
 * ABSTRACT FACTORY: factory of factories ( for families of related objects)
 *
 * For LLD interviews, Simple Factory is usually sufficient.
 *
 * */
public class NotificationFactory {

    // Simple Factory Method
    public static Notification create(String type) {
        return switch (type.toUpperCase()) {
            case "EMAIL" -> new EmailNotification();
            case "SMS" -> new SMSNotification();
            case "PUSH" -> new PushNotification();
            default -> throw new IllegalArgumentException("Unknow notification type: " + type);
        };
    }

    // Factory with configuration ( more realistic )
    public static Notification createForPriority(String priority) {
        return switch (priority.toUpperCase()) {
            case "LOW" -> new EmailNotification();
            case "MEDIUM" -> new PushNotification();
            case "HIGH", "URGENT" -> new SMSNotification();
            default -> new EmailNotification();
        };
    }
}
