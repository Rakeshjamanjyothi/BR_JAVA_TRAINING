
package com.banking.service;

import com.banking.dto.AccountRequest;
import com.banking.dto.AccountResponse;
import com.banking.entity.Account;
import com.banking.repository.AccountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.banking.exception.ResourceNotFoundException;

import java.util.List;

@Service
public class AccountService {

    private final AccountRepository accountRepository;

    // Constructor Injection
    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    // Create Account
    public AccountResponse createAccount(AccountRequest request) {

        if (accountRepository.existsByAccountNumber(
                request.getAccountNumber())) {

            throw new RuntimeException(
                    "Account number already exists!"
            );
        }

        Account account = new Account(
                request.getAccountHolder(),
                request.getAccountNumber(),
                request.getBalance()
        );

        Account savedAccount = accountRepository.save(account);

        return convertToResponse(savedAccount);
    }

    // Get All Accounts
    public List<AccountResponse> getAllAccounts() {

        return accountRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Get Account By ID
    public AccountResponse getAccountById(Long id) {

        Account account = accountRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Account not found with ID: " + id
                        )
                );

        return convertToResponse(account);
    }

    // Update Account
    @Transactional
    public AccountResponse updateAccount(
            Long id,
            AccountRequest request) {

        Account existingAccount = accountRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Account not found with ID: " + id
                        )
                );

        existingAccount.setAccountHolder(
                request.getAccountHolder()
        );

        Account updatedAccount =
                accountRepository.save(existingAccount);

        return convertToResponse(updatedAccount);
    }

    // Delete Account
    public void deleteAccount(Long id) {

        Account account = accountRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Account not found with ID: " + id
                        )
                );

        accountRepository.delete(account);
    }

    // Convert Entity to Response DTO
    private AccountResponse convertToResponse(Account account) {

        return new AccountResponse(
                account.getId(),
                account.getAccountHolder(),
                account.getAccountNumber(),
                account.getBalance()
        );
    }
}
