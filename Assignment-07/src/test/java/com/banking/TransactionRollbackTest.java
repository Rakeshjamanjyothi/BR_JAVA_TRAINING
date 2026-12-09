
package com.banking;

import com.banking.entity.Account;
import com.banking.entity.Transaction;
import com.banking.repository.AccountRepository;
import com.banking.repository.TransactionRepository;
import com.banking.service.TransactionService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;

@SpringBootTest(classes = BankingApplication.class)
class TransactionRollbackTest {

    @Autowired
    private TransactionService transactionService;

    @Autowired
    private AccountRepository accountRepository;

    @MockitoBean
    private TransactionRepository transactionRepository;

    @BeforeEach
    void setUp() {

        accountRepository.deleteAllById(
                List.of(900011, 900012)
        );

        Account sender =
                new Account(900011, "Rakesh", 5000.00);

        Account receiver =
                new Account(900012, "Rahul", 2000.00);

        accountRepository.saveAndFlush(sender);
        accountRepository.saveAndFlush(receiver);
    }

    @Test
    void testTransactionRollback() {

        // Simulate a failure while saving transaction history
        doThrow(new RuntimeException("Simulated database failure"))
                .when(transactionRepository)
                .save(any(Transaction.class));

        // Transfer should fail
        assertThrows(RuntimeException.class, () ->
                transactionService.transferFunds(
                        900011, 900012, 1000.00
                )
        );

        // Read the accounts again from the database
        Account sender =
                accountRepository.findById(900011).orElseThrow();

        Account receiver =
                accountRepository.findById(900012).orElseThrow();

        // Original balances must be restored
        assertEquals(5000.00, sender.getBalance(), 0.001);
        assertEquals(2000.00, receiver.getBalance(), 0.001);
    }
}
