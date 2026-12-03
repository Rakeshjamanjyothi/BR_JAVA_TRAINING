
package com.banking;

import com.banking.controller.BankingController;
import com.banking.dto.BankingRequest;
import com.banking.dto.BankingResponse;
import com.banking.model.BankAccount;
import com.banking.repository.AccountRepository;
import com.banking.service.BankingService;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        // 1. Create bank account
        BankAccount account = new BankAccount(101, "Rakesh", 1000);

        // 2. Create repository
        AccountRepository repository = new AccountRepository();

        // 3. Create service
        BankingService service = new BankingService(repository);

        // 4. Create controller
        BankingController controller = new BankingController(service);

        System.out.println("===== BANKING APPLICATION =====");
        System.out.println("Account Number: " + account.getAccountNumber());
        System.out.println("Account Holder: " + account.getAccountHolder());
        System.out.println("Initial Balance: " + account.getBalance());

        // 5. Create thread pool with two threads
        ExecutorService executor = Executors.newFixedThreadPool(2);

        // 6. Deposit operation
        Runnable depositTask = () -> {

            BankingRequest request =
                    new BankingRequest(101, "DEPOSIT", 500);

            BankingResponse response =
                    controller.handleTransaction(account, request);

            System.out.println(
                    Thread.currentThread().getName()
                            + " | " + response.getStatus()
                            + " | " + response.getMessage()
            );
        };

        // 7. Withdrawal operation
        Runnable withdrawalTask = () -> {

            BankingRequest request =
                    new BankingRequest(101, "WITHDRAW", 200);

            BankingResponse response =
                    controller.handleTransaction(account, request);

            System.out.println(
                    Thread.currentThread().getName()
                            + " | " + response.getStatus()
                            + " | " + response.getMessage()
            );
        };

        // 8. Submit tasks for concurrent execution
        executor.submit(depositTask);
        executor.submit(withdrawalTask);

        // 9. Stop accepting new tasks
        executor.shutdown();

        // 10. Wait until both tasks finish
        executor.awaitTermination(10, TimeUnit.SECONDS);

        // 11. Display final balance
        System.out.println("\n===== FINAL ACCOUNT DETAILS =====");
        System.out.println("Account Number: " + account.getAccountNumber());
        System.out.println("Account Holder: " + account.getAccountHolder());
        System.out.println("Final Balance: " + account.getBalance());

        // 12. Save and read account details
        controller.saveAccount(account);
        controller.readAccount();

        System.out.println("\n===== END =====");
    }
}
