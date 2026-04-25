package lld.atm;

public interface ATMState {
    void insertCard(ATM atm, Card card);
    void enterPin(ATM atm, String pin);
    void withdraw(ATM atm, double amount);
    void checkBalance(ATM atm);
    void ejectCard(ATM atm);
}
