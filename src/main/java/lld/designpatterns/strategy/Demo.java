package lld.designpatterns.strategy;

/**
 * ═══════════════════════════════════════════════════════════════
 *                    STRATEGY PATTERN
 * ═══════════════════════════════════════════════════════════════
 *
 * DEFINITION:
 *   Defines a family of algorithms, encapsulates each one, and
 *   makes them interchangeable. Strategy lets the algorithm vary
 *   independently from clients that use it.
 *
 * IDENTIFICATION IN INTERVIEWS:
 *   - "Support multiple types of X" (payment, pricing, sorting)
 *   - "Should be easy to add new X" (extensibility)
 *   - "Different users might use different X"
 *
 * STRUCTURE:
 *   1. Strategy Interface   → defines the contract
 *   2. Concrete Strategies  → implement different algorithms
 *   3. Context              → uses strategy via interface reference
 *
 * BENEFITS:
 *   ✓ Open/Closed Principle: add new strategies without changing existing code
 *   ✓ Single Responsibility: each strategy has one job
 *   ✓ Runtime flexibility: swap algorithms on the fly
 *   ✓ Eliminates conditional logic (no if-else chains)
 *
 * TRADE-OFFS:
 *   ✗ More classes (one per strategy)
 *   ✗ Client must know which strategy to use
 *
 * INTERVIEW TIP:
 *   This is the #1 most useful pattern in LLD. When you see
 *   "multiple ways to do X", immediately say "I'll use Strategy
 *   pattern here" - interviewers love it.
 */
public class Demo {
    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();
        cart.addItem("Laptop", 999.99);
        cart.addItem("Mouse", 29.99);

        // ── Strategy 1: Credit Card ──
        System.out.println("\n═══ Pay with Credit Card ═══");
        cart.checkout(new CreditCardPayment("4111111111111234", "Alice"));

        // ── Strategy 2: UPI ──
        cart.addItem("Keyboard", 79.99);
        System.out.println("\n═══ Pay with UPI ═══");
        cart.checkout(new UPIPayment("alice@upi"));

        // ── Strategy 3: Wallet (might fail!) ──
        cart.addItem("Monitor", 499.99);
        System.out.println("\n═══ Pay with Wallet (low balance) ═══");
        WalletPayment wallet = new WalletPayment(100.00);
        boolean success = cart.checkout(wallet);  // Fails!

        // Retry with different strategy at runtime!
        if (!success) {
            System.out.println("\n═══ Retry with Credit Card ═══");
            cart.checkout(new CreditCardPayment("5500000000000004", "Alice"));
        }

        /*
         * KEY TAKEAWAY:
         * - ShoppingCart never changed despite 3 different payment types
         * - Adding PayPal would need: 1 new class, 0 changes to existing code
         * - The strategy is decided by the CALLER, not the cart
         * - Failed strategy? Just swap it - no complex error handling in cart
         */
    }
}
