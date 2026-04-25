package lld.notification;

/**
 * Base interface for notification sending - used with Decorator pattern.
 */
public interface NotificationSender {
    void send(Notification notification);
}
