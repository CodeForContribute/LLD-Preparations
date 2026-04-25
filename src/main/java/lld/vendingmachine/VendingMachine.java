package lld.vendingmachine;

public class VendingMachine {
    private VendingMachineState state;
    private final Inventory inventory;
    private String selectedProduct;
    private double insertedMoney;

    public VendingMachine() {
        this.inventory = new Inventory();
        this.state = new ReadyState();
        this.insertedMoney = 0;
    }

    public void selectProduct(String name) { state.selectProduct(this, name); }
    public void insertMoney(double amount) { state.insertMoney(this, amount); }
    public void dispense() { state.dispense(this); }

    /** Cancels current transaction and returns the refund amount (0 if nothing to refund). */
    public double cancel() {
        double toRefund = insertedMoney;
        state.cancel(this);
        return toRefund;
    }

    void setState(VendingMachineState state) { this.state = state; }
    void setSelectedProduct(String name) { this.selectedProduct = name; }
    void addMoney(double amount) { this.insertedMoney += amount; }
    void resetTransaction() { this.selectedProduct = null; this.insertedMoney = 0; }

    Inventory getInventory() { return inventory; }
    String getSelectedProduct() { return selectedProduct; }
    double getInsertedMoney() { return insertedMoney; }
}
