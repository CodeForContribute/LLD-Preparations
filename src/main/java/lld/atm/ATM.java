package lld.atm;

public class ATM {
    private ATMState state;
    private final Bank bank;
    private Card currentCard;
    private Account currentAccount;
    private double cashAvailable;
    private final CashDispenser cashDispenser;
    private final TransactionLog transactionLog = new TransactionLog();

    public ATM(Bank bank, double cashAvailable) {
        this.bank = bank;
        this.cashAvailable = cashAvailable;
        this.state = new IdleState();
        // Chain: $100 -> $50 -> $20 -> $10
        CashDispenser d100 = new CashDispenser(100, 100);
        CashDispenser d50 = new CashDispenser(50, 100);
        CashDispenser d20 = new CashDispenser(20, 200);
        CashDispenser d10 = new CashDispenser(10, 500);
        d100.setNext(d50).setNext(d20).setNext(d10);
        this.cashDispenser = d100;
    }

    public TransactionLog getTransactionLog() { return transactionLog; }

    public void insertCard(Card card) { state.insertCard(this, card); }
    public void enterPin(String pin) { state.enterPin(this, pin); }
    public void withdraw(double amount) { state.withdraw(this, amount); }
    public void checkBalance() { state.checkBalance(this); }
    public void ejectCard() { state.ejectCard(this); }

    // Package-private setters for state management
    void setState(ATMState state) { this.state = state; }
    void setCurrentCard(Card card) { this.currentCard = card; }
    void setCurrentAccount(Account account) { this.currentAccount = account; }
    void setCashAvailable(double cash) { this.cashAvailable = cash; }

    Card getCurrentCard() { return currentCard; }
    Account getCurrentAccount() { return currentAccount; }
    Bank getBank() { return bank; }
    double getCashAvailable() { return cashAvailable; }
    CashDispenser getCashDispenser() { return cashDispenser; }
}
