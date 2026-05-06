package com.bank.service;

import com.bank.model.BankAccount;
import java.util.HashMap;
import java.util.Map;
import java.util.Collection;
import java.util.UUID;

public class BankService {
    private Map<String, BankAccount> accounts;

    public BankService() {
        this.accounts = new HashMap<>();
    }

    public BankAccount createAccount(String accountHolderName, double initialDeposit) {
        if (initialDeposit < 0) {
            throw new IllegalArgumentException("Initial deposit cannot be negative.");
        }
        String accountNumber = generateAccountNumber();
        BankAccount newAccount = new BankAccount(accountNumber, accountHolderName, initialDeposit);
        accounts.put(accountNumber, newAccount);
        return newAccount;
    }

    public void deposit(String accountNumber, double amount) {
        BankAccount account = getAccount(accountNumber);
        account.deposit(amount);
    }

    public void withdraw(String accountNumber, double amount) {
        BankAccount account = getAccount(accountNumber);
        account.withdraw(amount);
    }

    public double getBalance(String accountNumber) {
        BankAccount account = getAccount(accountNumber);
        return account.getBalance();
    }

    public Collection<BankAccount> getAllAccounts() {
        return accounts.values();
    }

    private BankAccount getAccount(String accountNumber) {
        BankAccount account = accounts.get(accountNumber);
        if (account == null) {
            throw new IllegalArgumentException("Account not found for account number: " + accountNumber);
        }
        return account;
    }

    private String generateAccountNumber() {
        return UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}
