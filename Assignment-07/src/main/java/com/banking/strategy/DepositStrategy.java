package com.banking.strategy;

import com.banking.entity.Account;

public class DepositStrategy implements AccountOperation {

    @Override
    public void execute(Account account, double amount) {

        account.setBalance(account.getBalance() + amount);

        System.out.println(
                Thread.currentThread().getName()
                        + " deposited: " + amount
        );
    }
}