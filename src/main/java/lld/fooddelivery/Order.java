package lld.fooddelivery;

import java.util.List;

public class Order {
    private final String orderId;
    private final Customer customer;
    private final Restaurant restaurant;
    private final List<OrderItem> items;
    private final double totalAmount;
    private DeliveryAgent agent;
    private OrderStatus status;

    public Order(String orderId, Customer customer, Restaurant restaurant, List<OrderItem> items) {
        this.orderId = orderId;
        this.customer = customer;
        this.restaurant = restaurant;
        this.items = items;
        this.totalAmount = items.stream().mapToDouble(OrderItem::getTotal).sum();
        this.status = OrderStatus.PLACED;
    }

    public void updateStatus(OrderStatus newStatus) {
        this.status = newStatus;
        System.out.println("  Order " + orderId + " -> " + newStatus);
    }

    public void assignAgent(DeliveryAgent agent) {
        this.agent = agent;
        agent.assign();
    }

    public String getOrderId() { return orderId; }
    public Customer getCustomer() { return customer; }
    public Restaurant getRestaurant() { return restaurant; }
    public double getTotalAmount() { return totalAmount; }
    public OrderStatus getStatus() { return status; }
    public DeliveryAgent getAgent() { return agent; }
}
