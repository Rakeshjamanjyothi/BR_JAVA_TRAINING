
package com.banking.controller;

import java.util.List;
import com.banking.dto.DepositRequest;
import com.banking.dto.WithdrawalRequest;
import com.banking.dto.TransactionRequest;
import com.banking.dto.TransactionResponse;
import com.banking.entity.Transaction;
import com.banking.service.TransactionService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(
            TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    // FUND TRANSFER
    @PostMapping("/transfer")
    public ResponseEntity<TransactionResponse> transfer(
            @Valid @RequestBody TransactionRequest request) {

        Transaction transaction = transactionService.transfer(
                request.getSenderAccountId(),
                request.getReceiverAccountId(),
                request.getAmount()
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(convertToResponse(transaction));
    }

    // DEPOSIT
    @PostMapping("/deposit")
    public ResponseEntity<TransactionResponse> deposit(
            @Valid @RequestBody DepositRequest request) {

        Transaction transaction = transactionService.deposit(
                request.getAccountId(),
                request.getAmount()
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(convertToResponse(transaction));
    }

    // WITHDRAWAL
    @PostMapping("/withdraw")
    public ResponseEntity<TransactionResponse> withdraw(
            @Valid @RequestBody WithdrawalRequest request) {

        Transaction transaction = transactionService.withdraw(
                request.getAccountId(),
                request.getAmount()
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(convertToResponse(transaction));
    }

    // CONVERT ENTITY TO RESPONSE DTO
    private TransactionResponse convertToResponse(
            Transaction transaction) {

        return new TransactionResponse(
                transaction.getId(),
                transaction.getTransactionType(),
                transaction.getAmount(),
                transaction.getDescription(),
                transaction.getTransactionDate(),
                transaction.getSenderAccountId(),
                transaction.getReceiverAccountId()
        );
    }


    // GET ALL TRANSACTIONS
    @GetMapping
    public ResponseEntity<List<TransactionResponse>> getAllTransactions() {

        List<TransactionResponse> responses =
                transactionService.getAllTransactions()
                        .stream()
                        .map(this::convertToResponse)
                        .toList();

        return ResponseEntity.ok(responses);
    }

    // GET SENT TRANSACTIONS
    @GetMapping("/sent/{accountId}")
    public ResponseEntity<List<TransactionResponse>> getSentTransactions(
            @PathVariable Long accountId) {

        List<TransactionResponse> responses =
                transactionService.getSentTransactions(accountId)
                        .stream()
                        .map(this::convertToResponse)
                        .toList();

        return ResponseEntity.ok(responses);
    }

    // GET RECEIVED TRANSACTIONS
    @GetMapping("/received/{accountId}")
    public ResponseEntity<List<TransactionResponse>> getReceivedTransactions(
            @PathVariable Long accountId) {

        List<TransactionResponse> responses =
                transactionService.getReceivedTransactions(accountId)
                        .stream()
                        .map(this::convertToResponse)
                        .toList();

        return ResponseEntity.ok(responses);
    }

}
