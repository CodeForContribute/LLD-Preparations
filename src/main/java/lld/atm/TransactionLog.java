package lld.atm;

import java.time.Instant;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class TransactionLog {
    public enum Type { WITHDRAW, BALANCE_INQUIRY, AUTH_SUCCESS, AUTH_FAILURE }

    public record Entry(Instant at, String cardId, Type type, double amount, String outcome) {
        @Override public String toString() {
            return at + " | " + cardId + " | " + type + " | $" + amount + " | " + outcome;
        }
    }

    private final List<Entry> entries = new CopyOnWriteArrayList<>();

    public void record(String cardId, Type type, double amount, String outcome) {
        entries.add(new Entry(Instant.now(), cardId, type, amount, outcome));
    }

    public List<Entry> getEntries() { return entries; }

    public void printAudit() {
        System.out.println("\n--- ATM Transaction Log ---");
        entries.forEach(e -> System.out.println("  " + e));
    }
}
