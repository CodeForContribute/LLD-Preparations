package lld.atm;

public class CardInsertedState implements ATMState {
    @Override public void insertCard(ATM atm, Card card) { System.out.println("Card already inserted"); }

    @Override
    public void enterPin(ATM atm, String pin) {
        Card card = atm.getCurrentCard();
        Account account = atm.getBank().getAccount(card.getAccountNumber());
        if (account != null && account.validatePin(pin)) {
            System.out.println("PIN verified successfully");
            atm.getTransactionLog().record(card.getCardNumber(),
                    TransactionLog.Type.AUTH_SUCCESS, 0, "ok");
            atm.setCurrentAccount(account);
            atm.setState(new AuthenticatedState());
        } else {
            System.out.println("Invalid PIN. Ejecting card.");
            atm.getTransactionLog().record(card.getCardNumber(),
                    TransactionLog.Type.AUTH_FAILURE, 0, "bad pin");
            atm.ejectCard();
        }
    }

    @Override public void withdraw(ATM atm, double amount) { System.out.println("Enter PIN first"); }
    @Override public void checkBalance(ATM atm) { System.out.println("Enter PIN first"); }

    @Override
    public void ejectCard(ATM atm) {
        System.out.println("Card ejected");
        atm.setCurrentCard(null);
        atm.setState(new IdleState());
    }
}
