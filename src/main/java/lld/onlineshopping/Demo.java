package lld.onlineshopping;

/**
 * ONLINE SHOPPING SYSTEM - Asked by: Amazon, Flipkart, Walmart
 *
 * APPROACH:
 * 1. Entities: Product (with stock), ShoppingCart, CartItem, Order
 * 2. Strategy pattern for payment methods (Credit Card, UPI, etc.)
 * 3. Checkout: reserve stock -> process payment -> create order -> clear cart
 * 4. Rollback stock if payment fails
 * 5. Synchronized stock reduction prevents overselling
 *
 * KEY DESIGN DECISIONS:
 * - Product stock is synchronized for thread safety
 * - Cart is per-user, stored in service map
 * - Order is immutable after creation (status changes only)
 * - Payment via Strategy pattern - easily extensible
 * - Stock reserved before payment, restored on failure
 *
 * DESIGN PATTERNS: Strategy (payment), Factory (orders), Observer (order status)
 */
public class Demo {
    public static void main(String[] args) {
        OnlineShoppingService shop = new OnlineShoppingService();
        shop.addProduct(new Product("P1", "Laptop", 999.99, 5));
        shop.addProduct(new Product("P2", "Mouse", 29.99, 50));
        shop.addProduct(new Product("P3", "Keyboard", 79.99, 20));

        // User adds items to cart
        ShoppingCart cart = shop.getCart("user1");
        cart.addItem(shop.getProduct("P1"), 1);
        cart.addItem(shop.getProduct("P2"), 2);
        System.out.println("Cart total: $" + cart.getTotal());

        // Checkout with credit card and a percent-off coupon.
        Order order = shop.checkout("user1",
                new CreditCardPayment("4111111111111234"),
                DiscountStrategy.percent(10));
        System.out.println("Order status: " + order.getStatus());
        System.out.println("Laptop stock remaining: " + shop.getProduct("P1").getStock());

        // Second user: spend-threshold coupon.
        ShoppingCart cart2 = shop.getCart("user2");
        cart2.addItem(shop.getProduct("P3"), 1);
        shop.checkout("user2", new CreditCardPayment("4111111111115678"),
                DiscountStrategy.threshold(50, 10));
    }
}
