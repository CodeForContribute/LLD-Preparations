package lld.stockexchange;

/**
 * STOCK EXCHANGE / ORDER MATCHING - Asked by: Goldman Sachs, Morgan Stanley, JP Morgan, Tower Research
 *
 * APPROACH:
 * 1. OrderBook per symbol: maintains buy (max-heap) and sell (min-heap) queues
 * 2. Price-Time Priority: best price matched first; ties broken by FIFO timestamp
 * 3. On new order: try to match against opposite side of the book
 * 4. Partial fills: order can be partially matched, remainder stays in book
 * 5. Trade executes at the resting order's price
 *
 * KEY DESIGN DECISIONS:
 * - PriorityQueue with custom Comparable: buy=descending price, sell=ascending price
 * - Order.compareTo handles both buy and sell ordering via type check
 * - Partial fills via reduceQuantity(); fully filled orders removed from queue
 * - Trade records both order IDs for audit trail
 * - StockExchange manages multiple OrderBooks (one per symbol)
 *
 * MATCHING ALGORITHM:
 * - New BUY: match against cheapest SELL orders where buy price >= sell price
 * - New SELL: match against most expensive BUY orders where buy price >= sell price
 *
 * DESIGN PATTERNS: Command (order as command), Observer (trade notifications)
 */
public class Demo {
    public static void main(String[] args) {
        StockExchange exchange = new StockExchange();
        exchange.registerSymbol("AAPL");
        exchange.registerSymbol("GOOG");

        System.out.println("=== Placing SELL orders ===");
        exchange.placeOrder("seller1", "AAPL", OrderType.SELL, 150.00, 100);
        exchange.placeOrder("seller2", "AAPL", OrderType.SELL, 151.00, 50);
        exchange.placeOrder("seller3", "AAPL", OrderType.SELL, 149.50, 75);

        exchange.showOrderBook("AAPL");

        System.out.println("\n=== Placing BUY order (matches!) ===");
        exchange.placeOrder("buyer1", "AAPL", OrderType.BUY, 150.50, 100);
        // Should match: 75 @ $149.50, then 25 @ $150.00

        exchange.showOrderBook("AAPL");

        System.out.println("\n=== More trades ===");
        exchange.placeOrder("buyer2", "AAPL", OrderType.BUY, 155.00, 200);
        // Should match remaining sells

        exchange.showOrderBook("AAPL");
    }
}
