package lld.onlineshopping;

import java.util.List;

public class Order {
    private final String orderId;
    private final String userId;
    private final List<CartItem> items;
    private final double totalAmount;
    private OrderStatus status;

    public Order(String orderId, String userId, List<CartItem> items, double totalAmount) {
        this.orderId = orderId;
        this.userId = userId;
        this.items = items;
        this.totalAmount = totalAmount;
        this.status = OrderStatus.PENDING;
    }

    public void confirm() { this.status = OrderStatus.CONFIRMED; }
    public void cancel() { this.status = OrderStatus.CANCELLED; }

    public String getOrderId() { return orderId; }
    public OrderStatus getStatus() { return status; }
    public double getTotalAmount() { return totalAmount; }
    public List<CartItem> getItems() { return items; }
}
