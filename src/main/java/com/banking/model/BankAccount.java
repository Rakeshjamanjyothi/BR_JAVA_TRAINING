
package com.banking.model;

public class BankAccount {

    private int accountNumber;
    private String accountHolder;
    private double balance;

    // Constructor
    public BankAccount(int accountNumber,
                       String accountHolder,
                       double balance) {

        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    // Deposit money
    public synchronized void deposit(double amount) {

        balance += amount;

    }

    // Withdraw money
    public synchronized void withdraw(double amount) {

        if (amount > balance) {
            throw new IllegalStateException(
                    "Insufficient balance!"
            );
        }

        balance -= amount;

    }

    // Get current balance
    public synchronized double getBalance() {

        return balance;

    }

    public int getAccountNumber() {

        return accountNumber;

    }

    public String getAccountHolder() {

        return accountHolder;

    }
}
