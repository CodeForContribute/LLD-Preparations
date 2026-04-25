package lld.splitwise;

import java.util.HashMap;
import java.util.Map;

public class User {
    private final String id;
    private final String name;
    private final Map<String, Double> balances; // userId -> amount owed

    public User(String id, String name) {
        this.id = id;
        this.name = name;
        this.balances = new java.util.concurrent.ConcurrentHashMap<>();
    }

    public synchronized void updateBalance(String userId, double amount) {
        balances.merge(userId, amount, Double::sum);
    }

    public Map<String, Double> getBalances() { return balances; }
    public String getId() { return id; }
    public String getName() { return name; }
}
