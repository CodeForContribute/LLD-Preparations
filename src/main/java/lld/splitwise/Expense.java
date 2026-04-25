package lld.splitwise;

import java.util.Map;

public class Expense {
    private final String description;
    private final double amount;
    private final String paidBy;
    private final Map<String, Double> shares;

    public Expense(String description, double amount, String paidBy, Map<String, Double> shares) {
        this.description = description;
        this.amount = amount;
        this.paidBy = paidBy;
        this.shares = shares;
    }

    public String getDescription() { return description; }
    public double getAmount() { return amount; }
    public String getPaidBy() { return paidBy; }
    public Map<String, Double> getShares() { return shares; }
}
