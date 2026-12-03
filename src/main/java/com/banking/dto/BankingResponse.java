
package com.banking.dto;

public class BankingResponse {

    private String status;
    private String message;
    private double balance;

    public BankingResponse(String status, String message, double balance) {
        this.status = status;
        this.message = message;
        this.balance = balance;
    }

    public String getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }

    public double getBalance() {
        return balance;
    }
}
