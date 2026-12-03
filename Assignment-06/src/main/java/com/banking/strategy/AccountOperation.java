package com.banking.strategy;

import com.banking.model.BankAccount;

public interface AccountOperation {

    void execute(BankAccount account, double amount);

}