package lld.designpatternsCopy.factoryCopy;

public class PushNotification implements Notification {
    @Override
    public void send(String recipient, String message) {
        System.out.println("  PUSH NOTIFICATION to " + recipient + ": " + message);
    }
}
