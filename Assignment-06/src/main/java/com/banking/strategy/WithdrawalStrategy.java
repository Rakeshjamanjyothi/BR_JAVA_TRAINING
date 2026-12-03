
package com.banking.strategy;

import com.banking.model.BankAccount;

public class WithdrawalStrategy implements AccountOperation {

    @Override
    public void execute(BankAccount account, double amount) {

        account.withdraw(amount);

        System.out.println(
                Thread.currentThread().getName()
                        + " withdrew: " + amount
        );
    }
}
