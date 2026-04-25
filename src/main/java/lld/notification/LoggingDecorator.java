package lld.notification;

public class LoggingDecorator extends NotificationSenderDecorator {
    public LoggingDecorator(NotificationSender wrapped) { super(wrapped); }

    @Override
    public void send(Notification notification) {
        System.out.println("  [LOG] Sending notification: " + notification.getSubject()
                + " (priority: " + notification.getPriority() + ")");
        wrapped.send(notification);
        System.out.println("  [LOG] Notification sent successfully");
    }
}
