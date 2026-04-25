package lld.designpatternsCopy.factoryCopy;

/*
* =============================
* FACTORY PATTERN - Complete Example
*
* ==============================
*
* Problem : Create different types of notifications( Email, SMS, Push)
*           without exposing creation logic to the client
*
* W/O FACTORY:
*    *   if (type == "EMAIL") return new EmailNotification();
 *   else if (type == "SMS") return new SMSNotification();
 *   // This if-else lives in EVERY place that creates notifications
 *
    WITH FACTORY:
 *   return NotificationFactory.create(type);
 *   // Creation logic centralized in ONE place
 */
public interface Notification {
    void send(String recipient, String message);
}
