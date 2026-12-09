
package com.banking.service;

import com.banking.dto.BankingRequest;
import com.banking.dto.BankingResponse;
import com.banking.entity.Account;
import com.banking.repository.AccountRepository;
import com.banking.strategy.AccountOperation;
import com.banking.strategy.DepositStrategy;
import com.banking.strategy.WithdrawalStrategy;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BankingService {

    private final AccountRepository repository;

    // Constructor injection
    public BankingService(AccountRepository repository) {
        this.repository = repository;
    }

    // Process deposit and withdrawal
    public BankingResponse processTransaction(
            Account account,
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

            // Save updated account using JPA
            repository.save(account);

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

    // CREATE / UPDATE
    public Account saveAccount(Account account) {
        return repository.save(account);
    }

    // READ ALL
    public List<Account> readAccounts() {
        return repository.findAll();
    }

    // READ ONE
    public Account findAccount(int accountNumber) {
        return repository.findById(accountNumber)
                .orElseThrow(() ->
                        new RuntimeException("Account not found!")
                );
    }

    // DELETE
    public void deleteAccount(int accountNumber) {
        repository.deleteById(accountNumber);
    }
}
