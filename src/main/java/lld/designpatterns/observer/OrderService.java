package lld.designpatterns.observer;

/*
 * STEP 4: The class that PUBLISHES events
 *   - Has-a EventManager (composition, not inheritance)
 *   - Fires events at appropriate points in business logic
 *   - Does NOT know who is listening or what they do
 */
public class OrderService {
    public final EventManager events;

    public OrderService() {
        this.events = new EventManager();
    }

    public void placeOrder(String orderId, String item, double amount) {
        System.out.println("\nPlacing order " + orderId + ": " + item + " ($" + amount + ")");
        // Business logic here...
        events.notify("ORDER_PLACED", "Order " + orderId + " for " + item);
    }

    public void shipOrder(String orderId) {
        System.out.println("\nShipping order " + orderId);
        events.notify("ORDER_SHIPPED", "Order " + orderId + " has been shipped");
    }

    public void deliverOrder(String orderId) {
        System.out.println("\nDelivering order " + orderId);
        events.notify("ORDER_DELIVERED", "Order " + orderId + " delivered successfully");
    }

    public void cancelOrder(String orderId) {
        System.out.println("\nCancelling order " + orderId);
        events.notify("ORDER_CANCELLED", "Order " + orderId + " has been cancelled");
    }
}
