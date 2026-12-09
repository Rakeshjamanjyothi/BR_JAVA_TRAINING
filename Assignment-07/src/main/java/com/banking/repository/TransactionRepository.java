package com.banking.repository;

import com.banking.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    // Find transactions sent by an account
    List<Transaction> findBySenderAccount_AccountNumber(int accountNumber);

    // Find transactions received by an account
    List<Transaction> findByReceiverAccount_AccountNumber(int accountNumber);
}