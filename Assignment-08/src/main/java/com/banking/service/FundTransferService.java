
package com.banking.service;

import org.springframework.stereotype.Service;

@Service
public class FundTransferService {

    private final AccountService accountService;

    // Constructor Injection
    public FundTransferService(AccountService accountService) {
        this.accountService = accountService;
        System.out.println("FundTransferService Bean Created!");
    }

    public void transferFunds(int senderAccount,
                              int receiverAccount,
                              double amount) {

        System.out.println("\n===== FUND TRANSFER STARTED =====");

        // 1. Validate transfer amount
        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Transfer amount must be greater than zero!"
            );
        }

        // 2. Validate sender and receiver are different
        if (senderAccount == receiverAccount) {
            throw new IllegalArgumentException(
                    "Sender and receiver accounts cannot be the same!"
            );
        }

        // 3. Validate both accounts exist
        accountService.validateAccount(senderAccount);
        accountService.validateAccount(receiverAccount);

        // 4. Check sufficient sender balance
        double senderBalance =
                accountService.getBalance(senderAccount);

        if (senderBalance < amount) {
            throw new RuntimeException("Insufficient balance!");
        }

        System.out.println("Sender Account: " + senderAccount);
        System.out.println("Receiver Account: " + receiverAccount);
        System.out.println("Transfer Amount: " + amount);

        System.out.println("\nBalances Before Transfer:");
        System.out.println("Sender Balance: "
                + accountService.getBalance(senderAccount));
        System.out.println("Receiver Balance: "
                + accountService.getBalance(receiverAccount));

        // Execute transfer
        accountService.debit(senderAccount, amount);
        accountService.credit(receiverAccount, amount);

        System.out.println("\nBalances After Transfer:");
        System.out.println("Sender Balance: "
                + accountService.getBalance(senderAccount));
        System.out.println("Receiver Balance: "
                + accountService.getBalance(receiverAccount));

        System.out.println("===== FUND TRANSFER COMPLETED =====");
    }
}
