package lld.designpatterns.observer;

import java.util.*;

/*
 * STEP 3: The Event Manager (Subject/Publisher)
 *   - Maintains map of event types -> list of listeners
 *   - Listeners can subscribe to SPECIFIC event types
 *   - When event fires, only relevant listeners are notified
 *
 * This is MORE FLEXIBLE than basic Observer because:
 *   - Listeners subscribe to specific events (not all events)
 *   - Multiple event types supported
 *   - Easy to add new event types
 */
public class EventManager {
    private final Map<String, List<EventListener>> listeners = new HashMap<>();

    public void subscribe(String eventType, EventListener listener) {
        listeners.computeIfAbsent(eventType, k -> new ArrayList<>()).add(listener);
    }

    public void unsubscribe(String eventType, EventListener listener) {
        List<EventListener> subs = listeners.get(eventType);
        if (subs != null) subs.remove(listener);
    }

    public void notify(String eventType, String data) {
        List<EventListener> subs = listeners.getOrDefault(eventType, List.of());
        for (EventListener listener : subs) {
            listener.onEvent(eventType, data);
        }
    }
}
