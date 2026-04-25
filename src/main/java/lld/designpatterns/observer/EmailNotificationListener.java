package lld.designpatterns.observer;

// STEP 2: Concrete observers - each reacts to events differently
public class EmailNotificationListener implements EventListener {
    private final String email;

    public EmailNotificationListener(String email) {
        this.email = email;
    }

    @Override
    public void onEvent(String eventType, String data) {
        System.out.println("  [EMAIL -> " + email + "] Event: " + eventType + " | " + data);
    }
}
