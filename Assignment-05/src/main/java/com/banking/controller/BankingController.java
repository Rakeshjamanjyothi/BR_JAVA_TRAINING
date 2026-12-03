
package com.banking.controller;

import com.banking.dto.BankingRequest;
import com.banking.dto.BankingResponse;
import com.banking.model.BankAccount;
import com.banking.service.BankingService;

public class BankingController {

    private final BankingService bankingService;

    //we inject service into controller
    public BankingController(BankingService bankingService) {
        this.bankingService = bankingService;
    }

    public BankingResponse handleTransaction(
            BankAccount account,
            BankingRequest request) {

        //handle transaction
        return bankingService.processTransaction(account, request);
    }

    public void saveAccount(BankAccount account) {
        bankingService.saveAccount(account);
    }

    public void readAccount() {
        bankingService.readAccount();
    }
}
