package lld.atm;

public class IdleState implements ATMState {
    @Override
    public void insertCard(ATM atm, Card card) {
        System.out.println("Card inserted: " + card.getCardNumber());
        atm.setCurrentCard(card);
        atm.setState(new CardInsertedState());
    }

    @Override public void enterPin(ATM atm, String pin) { System.out.println("Insert card first"); }
    @Override public void withdraw(ATM atm, double amount) { System.out.println("Insert card first"); }
    @Override public void checkBalance(ATM atm) { System.out.println("Insert card first"); }
    @Override public void ejectCard(ATM atm) { System.out.println("No card to eject"); }
}
