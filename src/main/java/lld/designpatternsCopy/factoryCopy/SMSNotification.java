package lld.designpatternsCopy.factoryCopy;

public class SMSNotification implements Notification{
    @Override
    public void send(String recipient, String message) {
        System.out.println("  SMS to " + recipient + ": " + message);
    }
}
