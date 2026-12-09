package com.banking.service;

import com.banking.entity.Account;
import com.banking.entity.Transaction;
import com.banking.repository.AccountRepository;
import com.banking.repository.TransactionRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TransactionService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    // Constructor injection
    public TransactionService(
            AccountRepository accountRepository,
            TransactionRepository transactionRepository) {

        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }

    // Transfer money between two accounts
    @Transactional
    public Transaction transferFunds(
            int senderAccountNumber,
            int receiverAccountNumber,
            double amount) {

        // Validate transfer amount
        if (amount <= 0) {
            throw new RuntimeException("Transfer amount must be greater than zero!");
        }

        // Find sender account
        Account sender = accountRepository.findById(senderAccountNumber)
                .orElseThrow(() ->
                        new RuntimeException("Sender account not found!"));

        // Find receiver account
        Account receiver = accountRepository.findById(receiverAccountNumber)
                .orElseThrow(() ->
                        new RuntimeException("Receiver account not found!"));

        // Prevent transferring to the same account
        if (senderAccountNumber == receiverAccountNumber) {
            throw new RuntimeException("Cannot transfer to the same account!");
        }

        // Check sender balance
        if (sender.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance!");
        }

        // Debit sender
        sender.setBalance(sender.getBalance() - amount);

        // Credit receiver
        receiver.setBalance(receiver.getBalance() + amount);

        // Save transaction history
        Transaction transaction = new Transaction(
                sender,
                receiver,
                amount,
                "TRANSFER"
        );

        accountRepository.save(sender);
        accountRepository.save(receiver);

        return transactionRepository.save(transaction);
    }

    // Get all transactions
    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }

    // Get outgoing transactions
    public List<Transaction> getSentTransactions(int accountNumber) {
        return transactionRepository
                .findBySenderAccount_AccountNumber(accountNumber);
    }

    // Get incoming transactions
    public List<Transaction> getReceivedTransactions(int accountNumber) {
        return transactionRepository
                .findByReceiverAccount_AccountNumber(accountNumber);
    }
}