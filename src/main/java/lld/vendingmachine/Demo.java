package lld.vendingmachine;

/**
 * VENDING MACHINE - Asked by: Amazon, Google, Samsung
 *
 * APPROACH:
 * 1. State pattern: Ready -> ProductSelected -> Dispensing -> Ready
 * 2. Each state defines valid transitions; invalid operations print errors
 * 3. Inventory tracks products and quantities separately
 * 4. Machine accumulates money and returns change after dispensing
 *
 * KEY DESIGN DECISIONS:
 * - State pattern eliminates nested if-else for machine operations
 * - Inventory is a separate concern (can be extended to slots/positions)
 * - Money handling: accumulate until sufficient, return change after dispense
 * - Cancel returns all inserted money and resets to Ready
 *
 * DESIGN PATTERNS: State, Singleton (can make VendingMachine singleton)
 */
public class Demo {
    public static void main(String[] args) {
        VendingMachine vm = new VendingMachine();
        vm.getInventory().addProduct(new Product("Coke", 1.50), 10);
        vm.getInventory().addProduct(new Product("Pepsi", 1.25), 5);
        vm.getInventory().addProduct(new Product("Water", 1.00), 20);

        System.out.println("=== Available Products ===");
        vm.getInventory().display();

        System.out.println("\n=== Purchase Coke ===");
        vm.selectProduct("Coke");
        vm.insertMoney(1.00);
        vm.insertMoney(1.00); // Will trigger dispense + change

        System.out.println("\n=== Purchase with cancel (verify refund) ===");
        vm.selectProduct("Pepsi");
        vm.insertMoney(0.50);
        vm.insertMoney(0.25);
        double refund = vm.cancel();
        System.out.println("Refund returned: $" + refund + " (expected $0.75)");
        if (Math.abs(refund - 0.75) > 1e-9) throw new IllegalStateException("Refund mismatch");

        System.out.println("\n=== Purchase Water ===");
        vm.selectProduct("Water");
        vm.insertMoney(1.00);
    }
}
