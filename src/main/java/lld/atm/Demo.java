package lld.atm;

/**
 * ATM MACHINE - Asked by: Goldman Sachs, Morgan Stanley, JP Morgan
 *
 * APPROACH:
 * 1. State pattern: ATM transitions through Idle -> CardInserted -> Authenticated states
 * 2. Chain of Responsibility: CashDispenser chain ($100 -> $50 -> $20 -> $10)
 * 3. Each state defines valid operations; invalid ones print error messages
 * 4. Bank holds accounts; ATM validates via Bank
 *
 * KEY DESIGN DECISIONS:
 * - State pattern eliminates complex if-else for ATM operations
 * - CashDispenser chain handles denomination logic cleanly
 * - Account validates PIN (bank-side auth in real systems)
 * - ATM tracks available cash independently from account balances
 *
 * DESIGN PATTERNS: State, Chain of Responsibility, Singleton (ATM can be)
 */
public class Demo {
    public static void main(String[] args) {
        Bank bank = new Bank("Chase");
        bank.addAccount(new Account("ACC-001", "1234", 5000.0));
        bank.addAccount(new Account("ACC-002", "5678", 1500.0));

        ATM atm = new ATM(bank, 50000.0);
        Card card1 = new Card("CARD-001", "ACC-001");

        System.out.println("=== ATM Session 1 ===");
        atm.insertCard(card1);
        atm.enterPin("1234");
        atm.checkBalance();
        atm.withdraw(280);
        atm.checkBalance();
        atm.ejectCard();

        System.out.println("\n=== ATM Session 2 (wrong PIN) ===");
        atm.insertCard(card1);
        atm.enterPin("0000");

        System.out.println("\n=== ATM Session 3 ===");
        Card card2 = new Card("CARD-002", "ACC-002");
        atm.insertCard(card2);
        atm.enterPin("5678");
        atm.withdraw(2000); // Should fail - insufficient funds
        atm.withdraw(25);   // Should fail - cannot make change with available denoms
        atm.withdraw(500);
        atm.ejectCard();

        atm.getTransactionLog().printAudit();
    }
}
