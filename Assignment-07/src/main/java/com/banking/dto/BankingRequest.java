
package com.banking.dto;

public class BankingRequest {

    private int accountNumber;
    private String operation;
    private double amount;

    public BankingRequest(int accountNumber, String operation, double amount) {
        this.accountNumber = accountNumber;
        this.operation = operation;
        this.amount = amount;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getOperation() {
        return operation;
    }

    public double getAmount() {
        return amount;
    }
}
