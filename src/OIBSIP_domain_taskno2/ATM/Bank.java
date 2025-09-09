package OIBSIP_domain_taskno2.ATM;

import java.util.HashMap;
import java.util.Map;

class Bank {
    private Map<String, Account> accounts;

    public Bank() {
        accounts = new HashMap<>();
        // Predefined accounts
        accounts.put("user1", new Account("user1", "1234", 5000));
        accounts.put("user2", new Account("user2", "5678", 7000));
    }

    public Account getAccount(String userId) {
        return accounts.get(userId);
    }
}
