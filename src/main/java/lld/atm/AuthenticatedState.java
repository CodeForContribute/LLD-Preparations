package lld.atm;

import java.util.Map;

public class AuthenticatedState implements ATMState {
    @Override public void insertCard(ATM atm, Card card) { System.out.println("Session active. Eject first."); }
    @Override public void enterPin(ATM atm, String pin) { System.out.println("Already authenticated"); }

    @Override
    public void withdraw(ATM atm, double amount) {
        Account account = atm.getCurrentAccount();
        String cardId = atm.getCurrentCard().getCardNumber();
        if (amount > account.getBalance()) {
            System.out.println("Insufficient funds. Balance: $" + account.getBalance());
            atm.getTransactionLog().record(cardId, TransactionLog.Type.WITHDRAW, amount, "insufficient funds");
            return;
        }
        if (amount > atm.getCashAvailable()) {
            System.out.println("ATM has insufficient cash");
            atm.getTransactionLog().record(cardId, TransactionLog.Type.WITHDRAW, amount, "atm empty");
            return;
        }
        Map<Integer, Integer> plan = atm.getCashDispenser().plan((int) amount);
        if (plan == null) {
            System.out.println("Cannot dispense $" + amount + " with available denominations");
            atm.getTransactionLog().record(cardId, TransactionLog.Type.WITHDRAW, amount, "cannot make change");
            return;
        }
        atm.getCashDispenser().commit(plan);
        account.debit(amount);
        atm.setCashAvailable(atm.getCashAvailable() - amount);
        atm.getTransactionLog().record(cardId, TransactionLog.Type.WITHDRAW, amount, "ok");
        System.out.println("Withdrawn: $" + amount + ". Remaining balance: $" + account.getBalance());
    }

    @Override
    public void checkBalance(ATM atm) {
        atm.getTransactionLog().record(atm.getCurrentCard().getCardNumber(),
                TransactionLog.Type.BALANCE_INQUIRY, 0, "ok");
        System.out.println("Balance: $" + atm.getCurrentAccount().getBalance());
    }

    @Override
    public void ejectCard(ATM atm) {
        System.out.println("Card ejected. Session ended.");
        atm.setCurrentCard(null);
        atm.setCurrentAccount(null);
        atm.setState(new IdleState());
    }
}
