package lld.designpatternsCopy.strategy;

/* STEP 3: Context class that USES the strategy
 *   - Holds a reference to the Strategy interface (NOT a concrete class)
 *   - Strategy can be set at construction time or changed at runtime
 *   - Context delegates the algorithm to the strategy object
 */
public class ShoppingCart {
    private double total;

    public ShoppingCart() {
        this.total = 0;
    }

    public void addItem(String item, long qty, double price) {
        total += (qty * price);
        System.out.println("Added: " + item + " (₹" + price + ")");
    }

    /*
     * KEY INSIGHT: The cart doesn't know HOW payment works.
     * It just calls strategy.pay(). This is the Strategy pattern.
     *
     * To add a new payment method (e.g., Bitcoin):
     *   1. Create BitcoinPayment implements PaymentStrategy
     *   2. Pass it to checkout()
     *   3. ZERO changes to ShoppingCart or other payment classes!
     */

    public boolean checkout(PaymentStrategy paymentStrategy) {
        System.out.println("\nCheckout: $" + total + " via " + paymentStrategy.getMethodName());
        boolean success = paymentStrategy.pay(total);
        if (success) {
            System.out.println("Order confirmed!");
            total = 0;
        } else {
            System.out.println("Payment failed. Try another method.");
        }
        return success;
    }

    public double getTotal() {
        return total;
    }
}
