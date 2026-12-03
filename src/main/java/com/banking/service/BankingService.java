
package com.banking.service;

import com.banking.dto.BankingRequest;
import com.banking.dto.BankingResponse;
import com.banking.model.BankAccount;
import com.banking.repository.AccountRepository;
import com.banking.strategy.AccountOperation;
import com.banking.strategy.DepositStrategy;
import com.banking.strategy.WithdrawalStrategy;

public class BankingService {

    private final AccountRepository repository;

    //constructor injection we inject repository into service
    public BankingService(AccountRepository repository) {
        this.repository = repository;
    }

    public BankingResponse processTransaction(
            BankAccount account,
            BankingRequest request) {

        try {

            AccountOperation strategy;

            if ("DEPOSIT".equalsIgnoreCase(request.getOperation())) {

                strategy = new DepositStrategy();

            } else if ("WITHDRAW".equalsIgnoreCase(request.getOperation())) {

                strategy = new WithdrawalStrategy();

            } else {

                return new BankingResponse(
                        "FAILED",
                        "Invalid banking operation!",
                        account.getBalance()
                );
            }

            strategy.execute(account, request.getAmount());

            return new BankingResponse(
                    "SUCCESS",
                    "Transaction completed successfully!",
                    account.getBalance()
            );

        } catch (RuntimeException e) {

            return new BankingResponse(
                    "FAILED",
                    e.getMessage(),
                    account.getBalance()
            );
        }
    }

    public void saveAccount(BankAccount account) {
        repository.saveAccount(account);
    }

    public void readAccount() {
        repository.readAccount();
    }
}
