package lld.vendingmachine;

public interface VendingMachineState {
    void selectProduct(VendingMachine machine, String productName);
    void insertMoney(VendingMachine machine, double amount);
    void dispense(VendingMachine machine);
    void cancel(VendingMachine machine);
}
