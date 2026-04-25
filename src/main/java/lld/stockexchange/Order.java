package lld.stockexchange;

import java.time.LocalDateTime;
import java.util.Comparator;

public class Order {
    /** Max-price, then FIFO. Used on the buy side of the book. */
    public static final Comparator<Order> BUY_PRIORITY =
            Comparator.comparingDouble(Order::getPrice).reversed()
                    .thenComparing(Order::getTimestamp);

    /** Min-price, then FIFO. Used on the sell side of the book. */
    public static final Comparator<Order> SELL_PRIORITY =
            Comparator.comparingDouble(Order::getPrice)
                    .thenComparing(Order::getTimestamp);

    private final String orderId;
    private final String userId;
    private final String symbol;
    private final OrderType type;
    private final double price;
    private int quantity;
    private final LocalDateTime timestamp;
    private boolean filled;

    public Order(String orderId, String userId, String symbol, OrderType type, double price, int quantity) {
        this.orderId = orderId;
        this.userId = userId;
        this.symbol = symbol;
        this.type = type;
        this.price = price;
        this.quantity = quantity;
        this.timestamp = LocalDateTime.now();
        this.filled = false;
    }

    public void reduceQuantity(int amount) {
        this.quantity -= amount;
        if (this.quantity <= 0) this.filled = true;
    }

    public String getOrderId() { return orderId; }
    public String getUserId() { return userId; }
    public String getSymbol() { return symbol; }
    public OrderType getType() { return type; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public boolean isFilled() { return filled; }
}
