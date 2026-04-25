package lld.stockexchange;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

public class StockExchange {
    private final Map<String, OrderBook> orderBooks = new HashMap<>();
    private final AtomicInteger orderCounter = new AtomicInteger(0);

    public void registerSymbol(String symbol) {
        orderBooks.put(symbol, new OrderBook(symbol));
    }

    public Order placeOrder(String userId, String symbol, OrderType type, double price, int quantity) {
        OrderBook book = orderBooks.get(symbol);
        if (book == null) throw new IllegalArgumentException("Unknown symbol: " + symbol);

        String orderId = "O-" + orderCounter.incrementAndGet();
        Order order = new Order(orderId, userId, symbol, type, price, quantity);
        System.out.println(type + " " + symbol + " " + quantity + " @ $" + price + " (by " + userId + ")");
        book.placeOrder(order);
        return order;
    }

    public void showOrderBook(String symbol) {
        orderBooks.get(symbol).showBook();
    }
}
