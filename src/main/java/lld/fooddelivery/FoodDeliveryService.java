package lld.fooddelivery;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class FoodDeliveryService {
    private final Map<String, Restaurant> restaurants = new java.util.concurrent.ConcurrentHashMap<>();
    private final Map<String, Customer> customers = new java.util.concurrent.ConcurrentHashMap<>();
    private final List<DeliveryAgent> agents = new java.util.concurrent.CopyOnWriteArrayList<>();
    private final Map<String, Order> orders = new java.util.concurrent.ConcurrentHashMap<>();
    private final DeliveryAssignmentStrategy assignmentStrategy;
    private final AtomicInteger orderCounter = new AtomicInteger(0);

    public FoodDeliveryService(DeliveryAssignmentStrategy strategy) {
        this.assignmentStrategy = strategy;
    }

    public void addRestaurant(Restaurant r) { restaurants.put(r.getId(), r); }
    public void addCustomer(Customer c) { customers.put(c.getId(), c); }
    public void addAgent(DeliveryAgent a) { agents.add(a); }

    public Order placeOrder(String customerId, String restaurantId, List<OrderItem> items) {
        Customer customer = customers.get(customerId);
        Restaurant restaurant = restaurants.get(restaurantId);
        if (!restaurant.isOpen()) throw new IllegalStateException("Restaurant is closed");

        String orderId = "FD-" + orderCounter.incrementAndGet();
        Order order = new Order(orderId, customer, restaurant, items);
        orders.put(orderId, order);

        System.out.println("Order " + orderId + " placed by " + customer.getName()
                + " from " + restaurant.getName() + " - $" + order.getTotalAmount());

        // Auto-confirm and assign agent (strategy sees the order for location-aware selection)
        order.updateStatus(OrderStatus.CONFIRMED);
        DeliveryAgent agent = assignmentStrategy.assignAgent(agents, order);
        if (agent != null) {
            order.assignAgent(agent);
            System.out.println("  Assigned to agent: " + agent.getName());
        } else {
            System.out.println("  No agents available, waiting...");
        }
        return order;
    }

    public void prepareOrder(String orderId) {
        orders.get(orderId).updateStatus(OrderStatus.PREPARING);
    }

    public void dispatchOrder(String orderId) {
        orders.get(orderId).updateStatus(OrderStatus.OUT_FOR_DELIVERY);
    }

    public void deliverOrder(String orderId) {
        Order order = orders.get(orderId);
        order.updateStatus(OrderStatus.DELIVERED);
        if (order.getAgent() != null) order.getAgent().free();
    }

    public void cancelOrder(String orderId) {
        Order order = orders.get(orderId);
        order.updateStatus(OrderStatus.CANCELLED);
        if (order.getAgent() != null) order.getAgent().free();
    }
}
