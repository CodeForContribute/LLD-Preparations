package lld.designpatterns.factory;

/*
 * ==========================================
 *   FACTORY PATTERN - Complete Example
 * ==========================================
 *
 * PROBLEM: Create different types of notifications (Email, SMS, Push)
 *          without exposing creation logic to the client.
 *
 * WITHOUT FACTORY:
 *   if (type == "EMAIL") return new EmailNotification();
 *   else if (type == "SMS") return new SMSNotification();
 *   // This if-else lives in EVERY place that creates notifications
 *
 * WITH FACTORY:
 *   return NotificationFactory.create(type);
 *   // Creation logic centralized in ONE place
 */
public interface Notification {
    void send(String recipient, String message);
}
