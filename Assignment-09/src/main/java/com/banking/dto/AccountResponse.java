
package com.banking.dto;

public class AccountResponse {

    private Long id;
    private String accountHolder;
    private String accountNumber;
    private double balance;

    public AccountResponse() {
    }

    public AccountResponse(
            Long id,
            String accountHolder,
            String accountNumber,
            double balance) {

        this.id = id;
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public void setAccountHolder(String accountHolder) {
        this.accountHolder = accountHolder;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}
