
package com.banking.service;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class AccountService {

    private final Map<Integer, Double> accounts = new HashMap<>();

    @PostConstruct
    public void initialize() {
        accounts.put(101, 10000.00);
        accounts.put(102, 5000.00);

        System.out.println("AccountService Bean Initialized!");
        System.out.println("Rakesh Initial Balance: " + accounts.get(101));
        System.out.println("Rahul Initial Balance: " + accounts.get(102));
    }

    public void validateAccount(int accountNumber) {
        if (!accounts.containsKey(accountNumber)) {
            throw new RuntimeException(
                    "Account not found: " + accountNumber
            );
        }
    }

    public double getBalance(int accountNumber) {
        validateAccount(accountNumber);
        return accounts.get(accountNumber);
    }

    public void debit(int accountNumber, double amount) {
        double balance = getBalance(accountNumber);

        if (balance < amount) {
            throw new RuntimeException("Insufficient balance!");
        }

        accounts.put(accountNumber, balance - amount);

        System.out.println("Amount Debited: " + amount);
    }

    public void credit(int accountNumber, double amount) {
        double balance = getBalance(accountNumber);

        accounts.put(accountNumber, balance + amount);

        System.out.println("Amount Credited: " + amount);
    }

    @PreDestroy
    public void cleanup() {
        System.out.println("AccountService Bean Destroyed!");
    }
}
