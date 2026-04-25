package lld.atm;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Chain of Responsibility: each handler tries to dispense its denomination,
 * then passes remainder to the next handler.
 *
 * Two-phase dispense: plan() simulates and returns a denomination breakdown
 * without mutating state; commit() deducts counts. This guarantees the
 * caller can fail atomically before debiting the account.
 */
public class CashDispenser {
    private final int denomination;
    private int count;
    private CashDispenser next;

    public CashDispenser(int denomination, int count) {
        this.denomination = denomination;
        this.count = count;
    }

    public CashDispenser setNext(CashDispenser next) {
        this.next = next;
        return next;
    }

    /** Returns a plan if the full amount can be dispensed, else null. */
    public Map<Integer, Integer> plan(int amount) {
        Map<Integer, Integer> plan = new LinkedHashMap<>();
        int remaining = planInternal(amount, plan);
        return remaining == 0 ? plan : null;
    }

    private int planInternal(int amount, Map<Integer, Integer> plan) {
        int needed = amount / denomination;
        int used = Math.min(needed, count);
        if (used > 0) plan.put(denomination, used);
        int remaining = amount - used * denomination;
        if (remaining == 0) return 0;
        if (next == null) return remaining;
        return next.planInternal(remaining, plan);
    }

    /** Commits the plan: deducts counts and prints dispensed notes. */
    public void commit(Map<Integer, Integer> plan) {
        CashDispenser node = this;
        while (node != null) {
            Integer notes = plan.get(node.denomination);
            if (notes != null && notes > 0) {
                node.count -= notes;
                System.out.println("  Dispensing " + notes + " x $" + node.denomination);
            }
            node = node.next;
        }
    }
}
