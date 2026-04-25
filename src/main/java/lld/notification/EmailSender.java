package lld.notification;

public class EmailSender implements NotificationSender {
    @Override
    public void send(Notification notification) {
        System.out.println("  EMAIL to " + notification.getRecipientId()
                + ": [" + notification.getSubject() + "] " + notification.getBody());
    }
}
