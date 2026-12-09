package com.banking.strategy;

import com.banking.entity.Account;

public interface AccountOperation {

    void execute(Account account, double amount);

}