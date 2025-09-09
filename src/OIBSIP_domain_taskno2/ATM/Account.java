package OIBSIP_domain_taskno2.ATM;

import java.util.List;
import java.util.ArrayList;

class Account {
    private String userId;
    private String userPin;
    private double balance;
    private List<String> transactionHistory;

    public Account(String userId, String userPin, double balance) {
        this.userId = userId;
        this.userPin = userPin;
        this.balance = balance;
        this.transactionHistory = new ArrayList<>();
    }

    public boolean authenticate(String inputPin) {
        return this.userPin.equals(inputPin);
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
        transactionHistory.add("Deposited: ₹" + amount);
    }

    public boolean withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            transactionHistory.add("Withdrawn: ₹" + amount);
            return true;
        }
        transactionHistory.add("Failed Withdrawal: ₹" + amount);
        return false;
    }

    public boolean transfer(Account target, double amount) {
        if (balance >= amount) {
            balance -= amount;
            target.balance += amount;
            transactionHistory.add("Transferred: ₹" + amount + " to " + target.getUserId());
            return true;
        }
        transactionHistory.add("Failed Transfer: ₹" + amount + " to " + target.getUserId());
        return false;
    }

    public String getUserId() {
        return userId;
    }

    public List<String> getTransactionHistory() {
        return transactionHistory;
    }
}
