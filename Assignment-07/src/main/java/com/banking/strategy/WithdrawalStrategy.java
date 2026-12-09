package com.banking.strategy;

import com.banking.entity.Account;

public class WithdrawalStrategy implements AccountOperation {

    @Override
    public void execute(Account account, double amount) {

        if (amount <= 0) {
            throw new RuntimeException("Withdrawal amount must be greater than zero!");
        }

        if (account.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance!");
        }

        account.setBalance(account.getBalance() - amount);

        System.out.println(
                Thread.currentThread().getName()
                        + " withdrew: " + amount
        );
    }
}