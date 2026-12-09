package com.banking;

import com.banking.entity.Account;
import com.banking.service.BankingService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Main implements CommandLineRunner {

    private final BankingService bankingService;

    // Constructor injection
    public Main(BankingService bankingService) {
        this.bankingService = bankingService;
    }

    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }

    @Override
    public void run(String... args) {

        System.out.println("===== BANKING APPLICATION =====");

        // 1. Create account
        Account account = new Account(101, "Rakesh", 1000.00);

        // 2. Save account using JPA
        bankingService.saveAccount(account);

        System.out.println("Account created successfully!");

        // 3. Deposit
        account = bankingService.findAccount(101);

        System.out.println("\nPerforming deposit...");

        account.setBalance(account.getBalance() + 500);
        bankingService.saveAccount(account);

        System.out.println("Balance after deposit: " + account.getBalance());

        // 4. Withdrawal
        account = bankingService.findAccount(101);

        System.out.println("\nPerforming withdrawal...");

        account.setBalance(account.getBalance() - 200);
        bankingService.saveAccount(account);

        System.out.println("Balance after withdrawal: " + account.getBalance());

        // 5. Display all accounts
        System.out.println("\n===== ACCOUNT DETAILS =====");

        bankingService.readAccounts().forEach(System.out::println);

        System.out.println("\n===== END =====");
    }
}