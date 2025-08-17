package com.company;

import java.util.ArrayList;

public class Bank {
    private ArrayList<Account> accounts;

    public Bank() {
        accounts = new ArrayList<>();
    }

    // Create new account
    public void createAccount(String accountNumber, String holderName, double initialBalance) {
        // check if account already exists
        if (getAccount(accountNumber) != null) {
            System.out.println("⚠️ Account with this number already exists!");
            return;
        }

        Account account = new Account(accountNumber, holderName, initialBalance);
        accounts.add(account);
        System.out.println("✅ Account created successfully!");
    }

    // Find account by account number
    public Account getAccount(String accountNumber) {
        for (Account acc : accounts) {
            if (acc.getAccountNumber().equals(accountNumber)) {
                return acc;
            }
        }
        return null; // not found
    }
}


