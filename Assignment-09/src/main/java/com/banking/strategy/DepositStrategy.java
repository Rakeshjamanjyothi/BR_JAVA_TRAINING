
package com.banking.strategy;

import com.banking.entity.Account;
import com.banking.entity.Transaction;
import com.banking.repository.AccountRepository;
import com.banking.repository.TransactionRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.banking.exception.ResourceNotFoundException;

@Component
public class DepositStrategy implements TransactionStrategy {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    // Constructor Injection
    public DepositStrategy(
            AccountRepository accountRepository,
            TransactionRepository transactionRepository) {

        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }

    @Override
    @Transactional
    public Transaction execute(
            Long senderAccountId,
            Long receiverAccountId,
            double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Deposit amount must be greater than zero!"
            );
        }

        Account account = accountRepository.findById(receiverAccountId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Account not found with ID: " + receiverAccountId
                        )
                );

        account.setBalance(account.getBalance() + amount);

        accountRepository.save(account);

        Transaction transaction = new Transaction(
                "DEPOSIT",
                amount,
                "Money deposited successfully",
                null,
                account.getId()
        );

        return transactionRepository.save(transaction);
    }
}
