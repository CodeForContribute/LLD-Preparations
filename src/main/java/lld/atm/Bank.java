package lld.atm;

import java.util.HashMap;
import java.util.Map;

public class Bank {
    private final String name;
    private final Map<String, Account> accounts;

    public Bank(String name) {
        this.name = name;
        this.accounts = new HashMap<>();
    }

    public void addAccount(Account account) { accounts.put(account.getAccountNumber(), account); }
    public Account getAccount(String accountNumber) { return accounts.get(accountNumber); }
    public String getName() { return name; }
}
