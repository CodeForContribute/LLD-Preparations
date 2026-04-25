package lld.vendingmachine;

public class ProductSelectedState implements VendingMachineState {
    @Override public void selectProduct(VendingMachine m, String name) { System.out.println("Already selected. Insert money or cancel."); }

    @Override
    public void insertMoney(VendingMachine m, double amount) {
        m.addMoney(amount);
        double price = m.getInventory().getProduct(m.getSelectedProduct()).getPrice();
        System.out.println("Inserted: $" + amount + ". Total: $" + m.getInsertedMoney());
        if (m.getInsertedMoney() >= price) {
            m.setState(new DispensingState());
            m.dispense();
        } else {
            System.out.println("Need $" + (price - m.getInsertedMoney()) + " more");
        }
    }

    @Override public void dispense(VendingMachine m) { System.out.println("Insert enough money first"); }

    @Override
    public void cancel(VendingMachine m) {
        System.out.println("Cancelled. Returning $" + m.getInsertedMoney());
        m.resetTransaction();
        m.setState(new ReadyState());
    }
}
