
package com.banking.service;

import com.banking.entity.Transaction;
import com.banking.repository.TransactionRepository;
import com.banking.strategy.DepositStrategy;
import com.banking.strategy.WithdrawalStrategy;
import com.banking.strategy.TransferStrategy;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionService {

    private final DepositStrategy depositStrategy;
    private final WithdrawalStrategy withdrawalStrategy;
    private final TransferStrategy transferStrategy;
    private final TransactionRepository transactionRepository;

    public TransactionService(
            DepositStrategy depositStrategy,
            WithdrawalStrategy withdrawalStrategy,
            TransferStrategy transferStrategy,
            TransactionRepository transactionRepository) {

        this.depositStrategy = depositStrategy;
        this.withdrawalStrategy = withdrawalStrategy;
        this.transferStrategy = transferStrategy;
        this.transactionRepository = transactionRepository;
    }

    // DEPOSIT
    public Transaction deposit(Long accountId, double amount) {
        return depositStrategy.execute(null, accountId, amount);
    }

    // WITHDRAWAL
    public Transaction withdraw(Long accountId, double amount) {
        return withdrawalStrategy.execute(accountId, null, amount);
    }

    // FUND TRANSFER
    public Transaction transfer(
            Long senderAccountId,
            Long receiverAccountId,
            double amount) {

        return transferStrategy.execute(
                senderAccountId,
                receiverAccountId,
                amount
        );
    }

    // GET ALL TRANSACTIONS
    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }

    // GET SENT TRANSACTIONS
    public List<Transaction> getSentTransactions(Long accountId) {
        return transactionRepository.findBySenderAccountId(accountId);
    }

    // GET RECEIVED TRANSACTIONS
    public List<Transaction> getReceivedTransactions(Long accountId) {
        return transactionRepository.findByReceiverAccountId(accountId);
    }
}
