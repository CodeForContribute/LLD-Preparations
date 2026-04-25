package lld.designpatterns.strategy;

public class WalletPayment implements PaymentStrategy {
    private double balance;

    public WalletPayment(double balance) {
        this.balance = balance;
    }

    @Override
    public boolean pay(double amount) {
        if (balance < amount) {
            System.out.println("Wallet payment FAILED: insufficient balance ($" + balance + ")");
            return false;
        }
        balance -= amount;
        System.out.println("Paid $" + amount + " via Wallet. Remaining: $" + balance);
        return true;
    }

    @Override
    public String getMethodName() { return "Wallet"; }
}
