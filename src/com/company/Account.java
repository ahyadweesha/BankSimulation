package com.company;

import java.util.ArrayList;
import java.util.List;

public class Account {
    private String accountNumber;
    private String holderName;
    private double balance;
    private List<String> transactionHistory;

    // Constructor
    public Account(String accountNumber, String holderName, double initialBalance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = initialBalance;
        this.transactionHistory = new ArrayList<>();
        transactionHistory.add("Account created with balance: " + initialBalance);
    }

    // Deposit
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            transactionHistory.add("Deposited: " + amount + " | Balance: " + balance);
            System.out.println("✅ Deposit successful.");
        } else {
            System.out.println("⚠️ Invalid deposit amount!");
        }
    }

    // Withdraw
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            transactionHistory.add("Withdrew: " + amount + " | Balance: " + balance);
            System.out.println("✅ Withdrawal successful.");
        } else {
            System.out.println("⚠️ Insufficient funds or invalid amount!");
        }
    }

    // get Balance
    public double getBalance() {
        return balance;
    }

    // Transaction history
    public void printTransactionHistory() {
        System.out.println("\n📜 Transaction History for " + holderName + ":");
        for (String transaction : transactionHistory) {
            System.out.println(transaction);
        }
    }

    // get account number
    public String getAccountNumber() {
        return accountNumber;
    }
}
