
package com.banking.repository;

import com.banking.model.BankAccount;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class AccountRepository {

    private static final String FILE_NAME = "accounts.txt";

    public void saveAccount(BankAccount account) {

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(FILE_NAME))) {

            writer.write(account.getAccountNumber() + ","
                    + account.getAccountHolder() + ","
                    + account.getBalance());

            System.out.println("Account saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving account: " + e.getMessage());
        }
    }

    public void readAccount() {

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(FILE_NAME))) {

            String line;

            System.out.println("\n===== SAVED ACCOUNT DETAILS =====");

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            System.out.println("Error reading account: " + e.getMessage());
        }
    }
}
