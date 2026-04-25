package lld.stockexchange;

import java.util.*;

/**
 * Order book for a single stock symbol.
 * Maintains buy orders (max heap by price) and sell orders (min heap by price).
 * Matches when best buy price >= best sell price.
 */
public class OrderBook {
    private final String symbol;
    private final PriorityQueue<Order> buyOrders;  // Max price first
    private final PriorityQueue<Order> sellOrders; // Min price first
    private final List<Trade> trades;

    public OrderBook(String symbol) {
        this.symbol = symbol;
        this.buyOrders = new PriorityQueue<>(Order.BUY_PRIORITY);
        this.sellOrders = new PriorityQueue<>(Order.SELL_PRIORITY);
        this.trades = new ArrayList<>();
    }

    public List<Trade> placeOrder(Order order) {
        List<Trade> newTrades = new ArrayList<>();

        if (order.getType() == OrderType.BUY) {
            // Match against sell orders
            while (!sellOrders.isEmpty() && !order.isFilled()) {
                Order bestSell = sellOrders.peek();
                if (order.getPrice() >= bestSell.getPrice()) {
                    Trade trade = executeTrade(order, bestSell);
                    newTrades.add(trade);
                    if (bestSell.isFilled()) sellOrders.poll();
                } else break;
            }
            if (!order.isFilled()) buyOrders.add(order);
        } else {
            // Match against buy orders
            while (!buyOrders.isEmpty() && !order.isFilled()) {
                Order bestBuy = buyOrders.peek();
                if (bestBuy.getPrice() >= order.getPrice()) {
                    Trade trade = executeTrade(bestBuy, order);
                    newTrades.add(trade);
                    if (bestBuy.isFilled()) buyOrders.poll();
                } else break;
            }
            if (!order.isFilled()) sellOrders.add(order);
        }

        trades.addAll(newTrades);
        return newTrades;
    }

    private Trade executeTrade(Order buyOrder, Order sellOrder) {
        int quantity = Math.min(buyOrder.getQuantity(), sellOrder.getQuantity());
        double price = sellOrder.getPrice(); // Execute at resting order's price
        buyOrder.reduceQuantity(quantity);
        sellOrder.reduceQuantity(quantity);
        Trade trade = new Trade(buyOrder.getOrderId(), sellOrder.getOrderId(), symbol, price, quantity);
        System.out.println("  " + trade);
        return trade;
    }

    public void showBook() {
        System.out.println("\n--- Order Book: " + symbol + " ---");
        System.out.println("BUY orders: " + buyOrders.size());
        buyOrders.forEach(o -> System.out.println("  $" + o.getPrice() + " x " + o.getQuantity()));
        System.out.println("SELL orders: " + sellOrders.size());
        sellOrders.forEach(o -> System.out.println("  $" + o.getPrice() + " x " + o.getQuantity()));
    }
}
