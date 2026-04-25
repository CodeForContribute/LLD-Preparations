package lld.vendingmachine;

public class ReadyState implements VendingMachineState {
    @Override
    public void selectProduct(VendingMachine m, String productName) {
        if (!m.getInventory().isAvailable(productName)) {
            System.out.println("Product not available: " + productName);
            return;
        }
        m.setSelectedProduct(productName);
        System.out.println("Selected: " + productName + " ($" + m.getInventory().getProduct(productName).getPrice() + ")");
        m.setState(new ProductSelectedState());
    }

    @Override public void insertMoney(VendingMachine m, double amount) { System.out.println("Select a product first"); }
    @Override public void dispense(VendingMachine m) { System.out.println("Select a product first"); }
    @Override public void cancel(VendingMachine m) { System.out.println("Nothing to cancel"); }
}
