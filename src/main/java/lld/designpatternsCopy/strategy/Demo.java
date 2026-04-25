package lld.designpatternsCopy.strategy;

public class Demo {
    public static void main(String[] args) {
        ShoppingCart shoppingCart = new ShoppingCart();
        shoppingCart.addItem("Laptop", 2, 1000000);
        shoppingCart.addItem("Mouse", 3, 3434);

        // --- Strategy 1: Credit Card ---
        System.out.println("\n═══ Pay with Credit Card ═══");
        shoppingCart.checkout(new CreditCardPayment("4111111111111234", "Alice"));

        // -- strategy 2 : UPI ---
        shoppingCart.addItem("Keyboard", 1, 3433);
        shoppingCart.checkout(new UPIPayment("alice@upi"));

        // ── Strategy 3: Wallet (might fail!) ──
        shoppingCart.addItem("Monitor", 2, 499.99);
        System.out.println("\n═══ Pay with Wallet (low balance) ═══");
        WalletPayment walletPayment = new WalletPayment(100.00);
        boolean success = shoppingCart.checkout(walletPayment);

        // retry with different strategy at runtime.
        if (!success) {
            System.out.println("\n═══ Retry with Credit Card ═══");
            shoppingCart.checkout(new CreditCardPayment("5500000000000004", "Alice"));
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
