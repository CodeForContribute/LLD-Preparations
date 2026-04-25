package lld.designpatterns.observer;

public class SMSNotificationListener implements EventListener {
    private final String phoneNumber;

    public SMSNotificationListener(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public void onEvent(String eventType, String data) {
        System.out.println("  [SMS -> " + phoneNumber + "] Event: " + eventType + " | " + data);
    }
}
