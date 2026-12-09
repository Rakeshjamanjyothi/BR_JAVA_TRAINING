
package com.banking.strategy;

import com.banking.entity.Account;
import com.banking.entity.Transaction;
import com.banking.repository.AccountRepository;
import com.banking.repository.TransactionRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.banking.exception.ResourceNotFoundException;

@Component
public class WithdrawalStrategy implements TransactionStrategy {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    // Constructor Injection
    public WithdrawalStrategy(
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
                    "Withdrawal amount must be greater than zero!"
            );
        }

        Account account = accountRepository.findById(senderAccountId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Account not found with ID: " + senderAccountId
                        )
                );

        if (account.getBalance() < amount) {
            throw new IllegalArgumentException("Insufficient balance!");
        }

        account.setBalance(account.getBalance() - amount);

        accountRepository.save(account);

        Transaction transaction = new Transaction(
                "WITHDRAWAL",
                amount,
                "Money withdrawn successfully",
                account.getId(),
                null
        );

        return transactionRepository.save(transaction);
    }
}
