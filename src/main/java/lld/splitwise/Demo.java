package lld.splitwise;

import java.util.List;

/**
 * SPLITWISE (Expense Sharing) - Asked by: Google, Uber, Flipkart
 *
 * APPROACH:
 * 1. Users maintain pairwise balances (who owes whom how much)
 * 2. Strategy pattern for split types: Equal, Exact, Percentage
 * 3. When expense is added, update balances between payer and participants
 * 4. Balance is a signed value: positive = owed to you, negative = you owe
 *
 * KEY DESIGN DECISIONS:
 * - Pairwise balance map avoids complex graph algorithms for simple queries
 * - SplitStrategy interface makes adding new split types trivial
 * - Expenses are immutable records for audit trail
 * - Balance updates are symmetric: if A owes B $10, B is owed $10 by A
 *
 * OPTIMIZATION: For "simplify debts", use min-cash-flow algorithm (graph-based)
 *
 * DESIGN PATTERNS: Strategy (split types), Observer (notifications)
 */
public class Demo {
    public static void main(String[] args) {
        SplitwiseService service = new SplitwiseService();
        service.addUser(new User("U1", "Alice"));
        service.addUser(new User("U2", "Bob"));
        service.addUser(new User("U3", "Charlie"));
        service.addUser(new User("U4", "Diana"));

        // Equal split: Alice pays $100 for dinner, split among all 4
        service.addExpense("Dinner", 100.0, "U1",
                List.of("U1", "U2", "U3", "U4"), new EqualSplitStrategy(), List.of());

        // Exact split: Bob pays $60, Alice owes 20, Charlie owes 30, Diana owes 10
        service.addExpense("Groceries", 60.0, "U2",
                List.of("U1", "U3", "U4"), new ExactSplitStrategy(), List.of(20.0, 30.0, 10.0));

        // Percent split: Charlie pays $200, Alice 40%, Bob 30%, Diana 30%
        service.addExpense("Hotel", 200.0, "U3",
                List.of("U1", "U2", "U4"), new PercentSplitStrategy(), List.of(40.0, 30.0, 30.0));

        service.showBalances();
        service.showBalancesForUser("U1");
        service.showSimplifiedDebts();

        // Alice settles part of her debt to Charlie.
        service.settleUp("U1", "U3", 30.0);
        service.showBalancesForUser("U1");
        service.showSimplifiedDebts();
    }
}
