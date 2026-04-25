package lld.notification;

public class PushSender implements NotificationSender {
    @Override
    public void send(Notification notification) {
        System.out.println("  PUSH to " + notification.getRecipientId()
                + ": " + notification.getSubject());
    }
}
