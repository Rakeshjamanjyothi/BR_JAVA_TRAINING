
package com.banking.strategy;

import com.banking.entity.Account;
import com.banking.entity.Transaction;
import com.banking.repository.AccountRepository;
import com.banking.repository.TransactionRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.banking.exception.ResourceNotFoundException;

@Component
public class TransferStrategy implements TransactionStrategy {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    // Constructor Injection
    public TransferStrategy(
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

        // Validate amount
        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Transfer amount must be greater than zero!"
            );
        }

        // Validate sender and receiver
        if (senderAccountId.equals(receiverAccountId)) {
            throw new IllegalArgumentException(
                    "Sender and receiver cannot be the same!"
            );
        }

        // Find sender account
        Account sender = accountRepository.findById(senderAccountId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Sender account not found with ID: " + senderAccountId
                        )
                );

        // Find receiver account
        Account receiver = accountRepository.findById(receiverAccountId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Receiver account not found with ID: " + receiverAccountId
                        )
                );

        // Check sufficient balance
        if (sender.getBalance() < amount) {
            throw new IllegalArgumentException("Insufficient balance!");
        }

        // Debit sender
        sender.setBalance(sender.getBalance() - amount);

        // Credit receiver
        receiver.setBalance(receiver.getBalance() + amount);

        accountRepository.save(sender);
        accountRepository.save(receiver);

        // Create transaction record
        Transaction transaction = new Transaction(
                "TRANSFER",
                amount,
                "Fund transferred successfully",
                sender.getId(),
                receiver.getId()
        );

        return transactionRepository.save(transaction);
    }
}
