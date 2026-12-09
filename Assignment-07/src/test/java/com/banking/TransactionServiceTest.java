package com.banking;

import com.banking.entity.Account;
import com.banking.entity.Transaction;
import com.banking.repository.AccountRepository;
import com.banking.repository.TransactionRepository;
import com.banking.service.TransactionService;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(classes = BankingApplication.class)
@Transactional
class TransactionServiceTest {

    @Autowired
    private TransactionService transactionService;

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    private Account sender;
    private Account receiver;

    @BeforeEach
    void setUp() {

        sender = new Account(900001, "Rakesh", 5000.00);
        receiver = new Account(900002, "Rahul", 2000.00);

        accountRepository.save(sender);
        accountRepository.save(receiver);
    }

    @Test
    void testSuccessfulTransfer() {

        Transaction transaction =
                transactionService.transferFunds(900001, 900002, 1000.00);

        Account updatedSender =
                accountRepository.findById(900001).orElseThrow();

        Account updatedReceiver =
                accountRepository.findById(900002).orElseThrow();

        assertEquals(4000.00, updatedSender.getBalance(), 0.001);
        assertEquals(3000.00, updatedReceiver.getBalance(), 0.001);

        assertEquals("TRANSFER", transaction.getTransactionType());
        assertEquals(1000.00, transaction.getAmount(), 0.001);

        assertTrue(transactionRepository.existsById(
                transaction.getTransactionId()));
    }

    @Test
    void testInsufficientBalance() {

        assertThrows(RuntimeException.class, () ->
                transactionService.transferFunds(900001, 900002, 10000.00)
        );

        Account updatedSender =
                accountRepository.findById(900001).orElseThrow();

        Account updatedReceiver =
                accountRepository.findById(900002).orElseThrow();

        assertEquals(5000.00, updatedSender.getBalance(), 0.001);
        assertEquals(2000.00, updatedReceiver.getBalance(), 0.001);
    }

    @Test
    void testInvalidReceiver() {

        assertThrows(RuntimeException.class, () ->
                transactionService.transferFunds(900001, 999999, 1000.00)
        );

        Account updatedSender =
                accountRepository.findById(900001).orElseThrow();

        assertEquals(5000.00, updatedSender.getBalance(), 0.001);
    }


    @Test
    void testGetAllTransactions() {

        // Perform two transfers
        transactionService.transferFunds(900001, 900002, 500.00);
        transactionService.transferFunds(900001, 900002, 300.00);

        // Retrieve all transactions
        List<Transaction> transactions =
                transactionService.getAllTransactions();

        assertEquals(2, transactions.size());
    }

    @Test
    void testGetSentTransactions() {

        // Rakesh sends money to Rahul
        transactionService.transferFunds(900001, 900002, 500.00);

        List<Transaction> sentTransactions =
                transactionService.getSentTransactions(900001);

        assertEquals(1, sentTransactions.size());
        assertEquals(900001,
                sentTransactions.get(0).getSenderAccount().getAccountNumber());
    }

    @Test
    void testGetReceivedTransactions() {

        // Rakesh sends money to Rahul
        transactionService.transferFunds(900001, 900002, 500.00);

        List<Transaction> receivedTransactions =
                transactionService.getReceivedTransactions(900002);

        assertEquals(1, receivedTransactions.size());
        assertEquals(900002,
                receivedTransactions.get(0).getReceiverAccount().getAccountNumber());
    }

}