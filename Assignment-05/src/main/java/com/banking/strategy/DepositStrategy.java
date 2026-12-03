
package com.banking.strategy;

import com.banking.model.BankAccount;

public class DepositStrategy implements AccountOperation {

    @Override
    public void execute(BankAccount account, double amount) {

        account.deposit(amount);

        System.out.println(
                Thread.currentThread().getName()
                        + " deposited: " + amount
        );
    }
}
