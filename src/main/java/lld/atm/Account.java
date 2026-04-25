package lld.atm;

public class Account {
    private final String accountNumber;
    private final String pin;
    private double balance;

    public Account(String accountNumber, String pin, double balance) {
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.balance = balance;
    }

    public boolean validatePin(String inputPin) { return this.pin.equals(inputPin); }
    public double getBalance() { return balance; }
    public void debit(double amount) {
        if (amount > balance) throw new IllegalStateException("Insufficient funds");
        balance -= amount;
    }
    public void credit(double amount) { balance += amount; }
    public String getAccountNumber() { return accountNumber; }
}
