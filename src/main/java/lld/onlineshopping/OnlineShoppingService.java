package lld.onlineshopping;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class OnlineShoppingService {
    private final Map<String, Product> catalog = new HashMap<>();
    private final Map<String, ShoppingCart> carts = new HashMap<>();
    private final List<Order> orders = new ArrayList<>();
    private final AtomicInteger orderCounter = new AtomicInteger(0);

    public void addProduct(Product product) { catalog.put(product.getId(), product); }
    public Product getProduct(String id) { return catalog.get(id); }

    public ShoppingCart getCart(String userId) {
        return carts.computeIfAbsent(userId, k -> new ShoppingCart());
    }

    public Order checkout(String userId, PaymentStrategy payment) {
        return checkout(userId, payment, null);
    }

    /** Overload that applies a discount strategy to the subtotal before payment. */
    public Order checkout(String userId, PaymentStrategy payment, DiscountStrategy discount) {
        ShoppingCart cart = getCart(userId);
        if (cart.getItems().isEmpty()) throw new IllegalStateException("Cart is empty");

        List<CartItem> reserved = new ArrayList<>();
        try {
            for (CartItem item : cart.getItems()) {
                if (!item.getProduct().reduceStock(item.getQuantity())) {
                    throw new IllegalStateException("Insufficient stock for: " + item.getProduct().getName());
                }
                reserved.add(item);
            }

            double subtotal = cart.getTotal();
            double discountAmount = discount == null ? 0 : discount.calculateDiscount(subtotal);
            double total = subtotal - discountAmount;
            if (discountAmount > 0) {
                System.out.println("Applied " + discount.getDescription()
                        + ": -$" + String.format("%.2f", discountAmount));
            }

            if (!payment.pay(total)) {
                throw new IllegalStateException("Payment failed");
            }

            String orderId = "ORD-" + orderCounter.incrementAndGet();
            Order order = new Order(orderId, userId, new ArrayList<>(cart.getItems()), total);
            order.confirm();
            orders.add(order);
            cart.clear();

            System.out.println("Order " + orderId + " confirmed. Total: $" + String.format("%.2f", total));
            return order;
        } catch (RuntimeException e) {
            // Restore only items we actually reserved in this call.
            reserved.forEach(item -> item.getProduct().restoreStock(item.getQuantity()));
            throw e;
        }
    }
}
