package lld.fooddelivery;

import java.util.List;

/**
 * FOOD DELIVERY SYSTEM - Asked by: Uber Eats, Swiggy, DoorDash, Zomato
 *
 * APPROACH:
 * 1. Entities: Restaurant (with menu), Customer, DeliveryAgent, Order
 * 2. Order lifecycle: PLACED -> CONFIRMED -> PREPARING -> OUT_FOR_DELIVERY -> DELIVERED
 * 3. Strategy pattern for delivery agent assignment (first available, nearest, load balanced)
 * 4. Service orchestrates the full flow: place -> assign agent -> prepare -> dispatch -> deliver
 *
 * KEY DESIGN DECISIONS:
 * - DeliveryAssignmentStrategy decouples agent selection logic
 * - Order tracks status transitions (State pattern applicable)
 * - Agent availability tracked with simple boolean (can extend to location-based)
 * - Restaurant has menu with item availability
 * - Order items calculated at placement time (price snapshot)
 *
 * DESIGN PATTERNS: Strategy (agent assignment), State (order lifecycle), Observer (status updates)
 */
public class Demo {
    public static void main(String[] args) {
        // Proximity-based assignment (the standard Swiggy/Zomato follow-up).
        FoodDeliveryService service = new FoodDeliveryService(new NearestAgentStrategy());

        Restaurant r1 = new Restaurant("R1", "Pizza Palace",
                new Location(37.7749, -122.4194)); // SF city center
        r1.addMenuItem(new MenuItem("M1", "Margherita Pizza", 12.99));
        r1.addMenuItem(new MenuItem("M2", "Pepperoni Pizza", 14.99));
        r1.addMenuItem(new MenuItem("M3", "Garlic Bread", 5.99));
        service.addRestaurant(r1);

        service.addCustomer(new Customer("C1", "Alice", "123 Main St"));
        service.addCustomer(new Customer("C2", "Bob", "456 Oak Ave"));

        // Dave is across town, Eve is a block away — nearest-strategy should pick Eve.
        service.addAgent(new DeliveryAgent("A1", "Dave", new Location(37.8000, -122.4500)));
        service.addAgent(new DeliveryAgent("A2", "Eve",  new Location(37.7750, -122.4200)));

        // Order 1
        Order o1 = service.placeOrder("C1", "R1", List.of(
                new OrderItem(r1.getMenuItem("M1"), 2),
                new OrderItem(r1.getMenuItem("M3"), 1)));

        // Order 2
        Order o2 = service.placeOrder("C2", "R1", List.of(
                new OrderItem(r1.getMenuItem("M2"), 1)));

        // Process order 1
        System.out.println("\n--- Processing Order 1 ---");
        service.prepareOrder(o1.getOrderId());
        service.dispatchOrder(o1.getOrderId());
        service.deliverOrder(o1.getOrderId());

        // Cancel order 2
        System.out.println("\n--- Cancelling Order 2 ---");
        service.cancelOrder(o2.getOrderId());
    }
}
