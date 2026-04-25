package lld.designpatterns.observer;

public class AnalyticsListener implements EventListener {
    @Override
    public void onEvent(String eventType, String data) {
        System.out.println("  [ANALYTICS] Tracking: " + eventType + " -> " + data);
    }
}
