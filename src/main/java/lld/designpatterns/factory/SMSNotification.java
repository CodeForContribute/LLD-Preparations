package lld.designpatterns.factory;

public class SMSNotification implements Notification {
    @Override
    public void send(String recipient, String message) {
        System.out.println("  SMS to " + recipient + ": " + message);
    }
}
