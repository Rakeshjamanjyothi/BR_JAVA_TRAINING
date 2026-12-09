package com.banking;

import com.banking.dto.BankingRequest;
import com.banking.dto.BankingResponse;
import com.banking.entity.Account;
import com.banking.repository.AccountRepository;
import com.banking.service.BankingService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(classes = BankingApplication.class)
@Transactional
class BankingServiceTest {

    @Autowired
    private BankingService bankingService;

    @Autowired
    private AccountRepository repository;

    private Account account;

    @BeforeEach
    void setUp() {

        account = new Account(101, "Rakesh", 1000.0);

        repository.save(account);
    }

    @Test
    void testDeposit() {

        BankingRequest request =
                new BankingRequest(101, "DEPOSIT", 500.0);

        BankingResponse response =
                bankingService.processTransaction(account, request);

        assertEquals("SUCCESS", response.getStatus());
        assertEquals(1500.0, account.getBalance(), 0.001);
    }

    @Test
    void testWithdrawal() {

        BankingRequest request =
                new BankingRequest(101, "WITHDRAW", 300.0);

        BankingResponse response =
                bankingService.processTransaction(account, request);

        assertEquals("SUCCESS", response.getStatus());
        assertEquals(700.0, account.getBalance(), 0.001);
    }

    @Test
    void testInsufficientBalance() {

        BankingRequest request =
                new BankingRequest(101, "WITHDRAW", 2000.0);

        BankingResponse response =
                bankingService.processTransaction(account, request);

        assertEquals("FAILED", response.getStatus());
        assertEquals(1000.0, account.getBalance(), 0.001);
    }
}