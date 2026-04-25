package lld.vendingmachine;

public class DispensingState implements VendingMachineState {
    @Override public void selectProduct(VendingMachine m, String name) { System.out.println("Dispensing..."); }
    @Override public void insertMoney(VendingMachine m, double amount) { System.out.println("Dispensing..."); }

    @Override
    public void dispense(VendingMachine m) {
        Product product = m.getInventory().getProduct(m.getSelectedProduct());
        double change = m.getInsertedMoney() - product.getPrice();
        m.getInventory().reduceQuantity(m.getSelectedProduct());
        System.out.println("Dispensed: " + product.getName());
        if (change > 0) System.out.println("Change returned: $" + change);
        m.resetTransaction();
        m.setState(new ReadyState());
    }

    @Override public void cancel(VendingMachine m) { System.out.println("Cannot cancel during dispensing"); }
}
