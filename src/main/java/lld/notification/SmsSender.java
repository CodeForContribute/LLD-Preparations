package lld.notification;

public class SmsSender implements NotificationSender {
    @Override
    public void send(Notification notification) {
        System.out.println("  SMS to " + notification.getRecipientId()
                + ": " + notification.getBody());
    }
}
