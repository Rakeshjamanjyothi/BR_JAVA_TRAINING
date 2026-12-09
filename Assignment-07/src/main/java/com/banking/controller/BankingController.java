package com.banking.controller;

import com.banking.dto.BankingRequest;
import com.banking.dto.BankingResponse;
import com.banking.entity.Account;
import com.banking.service.BankingService;

import java.util.List;

public class BankingController {

    private final BankingService bankingService;

    public BankingController(BankingService bankingService) {
        this.bankingService = bankingService;
    }

    public BankingResponse handleTransaction(
            Account account,
            BankingRequest request) {

        return bankingService.processTransaction(account, request);
    }

    public Account saveAccount(Account account) {
        return bankingService.saveAccount(account);
    }

    public List<Account> readAccounts() {
        return bankingService.readAccounts();
    }
}