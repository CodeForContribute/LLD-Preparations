package lld.splitwise;

import java.util.*;

public class SplitwiseService {
    private final Map<String, User> users = new java.util.concurrent.ConcurrentHashMap<>();
    private final List<Expense> expenses = new java.util.concurrent.CopyOnWriteArrayList<>();

    public void addUser(User user) { users.put(user.getId(), user); }

    public void addExpense(String description, double amount, String paidById,
                           List<String> participantIds, SplitStrategy strategy, List<Double> params) {
        Map<String, Double> shares = strategy.calculateShares(amount, participantIds, params);
        Expense expense = new Expense(description, amount, paidById, shares);
        expenses.add(expense);

        // Update balances
        for (Map.Entry<String, Double> entry : shares.entrySet()) {
            String participantId = entry.getKey();
            double share = entry.getValue();
            if (!participantId.equals(paidById)) {
                users.get(paidById).updateBalance(participantId, share);
                users.get(participantId).updateBalance(paidById, -share);
            }
        }
        System.out.println("Expense added: " + description + " ($" + amount + " paid by " + users.get(paidById).getName() + ")");
    }

    /**
     * Direct settlement: `fromId` pays `toId` the given amount in cash,
     * reducing the mutual debt. If from owes more than `amount`, they still
     * owe the remainder; if less, the overpayment flips the sign.
     */
    public void settleUp(String fromId, String toId, double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Settlement amount must be positive");
        User from = users.get(fromId);
        User to   = users.get(toId);
        if (from == null || to == null) throw new IllegalArgumentException("Unknown user");

        // Balance convention: user.balances[other] > 0 means "other owes me".
        // from pays to: from's debt to 'to' shrinks, and 'to's credit toward from shrinks.
        from.updateBalance(toId, amount);   // from's (negative) balance toward 'to' moves toward 0
        to.updateBalance(fromId, -amount);  // to's (positive) balance from 'from' moves toward 0
        System.out.println("Settlement: " + from.getName() + " paid " + to.getName()
                + " $" + String.format("%.2f", amount));
    }

    public void showBalances() {
        System.out.println("\n--- Balances ---");
        for (User user : users.values()) {
            for (Map.Entry<String, Double> entry : user.getBalances().entrySet()) {
                double amount = entry.getValue();
                if (amount > 0) {
                    System.out.println(users.get(entry.getKey()).getName() + " owes " + user.getName() + ": $" + amount);
                }
            }
        }
    }

    public void showBalancesForUser(String userId) {
        User user = users.get(userId);
        System.out.println("\nBalances for " + user.getName() + ":");
        user.getBalances().forEach((otherId, amount) -> {
            if (amount > 0) System.out.println("  " + users.get(otherId).getName() + " owes you $" + amount);
            else if (amount < 0) System.out.println("  You owe " + users.get(otherId).getName() + " $" + (-amount));
        });
    }

    /**
     * Simplify debts using a greedy min-cash-flow algorithm.
     *
     * Step 1: compute each user's net balance (sum over pairwise balances).
     * Step 2: repeatedly settle the max creditor against the max debtor;
     *         each iteration zeros at least one of the two, so the loop
     *         runs at most N-1 times and produces N-1 or fewer transfers —
     *         which is the minimum possible for a fully-connected group
     *         (optimal min-cash-flow is NP-hard in general, but this greedy
     *         matches the standard interview answer).
     */
    public List<Settlement> simplifyDebts() {
        Map<String, Double> net = new HashMap<>();
        for (User u : users.values()) {
            double balance = u.getBalances().values().stream().mapToDouble(Double::doubleValue).sum();
            if (Math.abs(balance) > 0.01) net.put(u.getId(), balance);
        }

        List<Settlement> settlements = new ArrayList<>();
        while (!net.isEmpty()) {
            Map.Entry<String, Double> creditor = net.entrySet().stream()
                    .max(Map.Entry.comparingByValue()).orElse(null);
            Map.Entry<String, Double> debtor = net.entrySet().stream()
                    .min(Map.Entry.comparingByValue()).orElse(null);
            if (creditor == null || debtor == null
                    || creditor.getValue() <= 0.01 || debtor.getValue() >= -0.01) break;

            double amount = Math.min(creditor.getValue(), -debtor.getValue());
            settlements.add(new Settlement(debtor.getKey(), creditor.getKey(), amount));

            double newCreditor = creditor.getValue() - amount;
            double newDebtor = debtor.getValue() + amount;
            if (Math.abs(newCreditor) < 0.01) net.remove(creditor.getKey());
            else net.put(creditor.getKey(), newCreditor);
            if (Math.abs(newDebtor) < 0.01) net.remove(debtor.getKey());
            else net.put(debtor.getKey(), newDebtor);
        }
        return settlements;
    }

    public void showSimplifiedDebts() {
        List<Settlement> settlements = simplifyDebts();
        System.out.println("\n--- Simplified Debts (" + settlements.size() + " transfers) ---");
        if (settlements.isEmpty()) {
            System.out.println("  All settled!");
            return;
        }
        for (Settlement s : settlements) {
            System.out.println("  " + users.get(s.fromUserId()).getName()
                    + " pays " + users.get(s.toUserId()).getName()
                    + " $" + String.format("%.2f", s.amount()));
        }
    }

    public record Settlement(String fromUserId, String toUserId, double amount) {}
}
