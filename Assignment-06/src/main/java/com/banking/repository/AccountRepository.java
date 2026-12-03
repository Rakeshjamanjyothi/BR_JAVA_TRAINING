
package com.banking.repository;

import com.banking.dbconfig.DBConnection;
import com.banking.model.BankAccount;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AccountRepository {

    // CREATE
    public void saveAccount(BankAccount account) {

        String sql = "INSERT INTO accounts " +
                "(account_number, account_holder, balance) " +
                "VALUES (?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, account.getAccountNumber());
            statement.setString(2, account.getAccountHolder());
            statement.setDouble(3, account.getBalance());

            int rows = statement.executeUpdate();

            if (rows > 0) {
                System.out.println("Account saved successfully!");
            }

        } catch (SQLException e) {
            System.out.println("Error saving account: " + e.getMessage());
        }
    }

    // READ
    public void readAccount() {

        String sql = "SELECT * FROM accounts";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            System.out.println("\n===== ACCOUNT DETAILS =====");

            while (resultSet.next()) {

                int accountNumber = resultSet.getInt("account_number");
                String accountHolder = resultSet.getString("account_holder");
                double balance = resultSet.getDouble("balance");

                System.out.println("Account Number: " + accountNumber);
                System.out.println("Account Holder: " + accountHolder);
                System.out.println("Balance: " + balance);
                System.out.println("---------------------------");
            }

        } catch (SQLException e) {
            System.out.println("Error reading accounts: " + e.getMessage());
        }
    } // IMPORTANT: readAccount ends here


    // DELETE: Remove account from MySQL
    public void deleteAccount(int accountNumber) {

        String sql = "DELETE FROM accounts WHERE account_number = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, accountNumber);

            int rows = statement.executeUpdate();

            if (rows > 0) {
                System.out.println("Account deleted successfully!");
            } else {
                System.out.println("Account not found!");
            }

        } catch (SQLException e) {
            System.out.println("Error deleting account: " + e.getMessage());
        }
    }

    // UPDATE
    public void updateAccount(int accountNumber, double newBalance) {

        String sql = "UPDATE accounts SET balance = ? WHERE account_number = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setDouble(1, newBalance);
            statement.setInt(2, accountNumber);

            int rows = statement.executeUpdate();

            if (rows > 0) {
                System.out.println("Account updated successfully!");
            } else {
                System.out.println("Account not found!");
            }

        } catch (SQLException e) {
            System.out.println("Error updating account: " + e.getMessage());
        }
    }


    // FUND TRANSFER: Transfer money between two accounts
    public void transferFunds(int fromAccount, int toAccount, double amount) {

        if (amount <= 0) {
            System.out.println("Transfer amount must be greater than zero!");
            return;
        }

        if (fromAccount == toAccount) {
            System.out.println("Source and destination accounts must be different!");
            return;
        }

        String debitSQL =
                "UPDATE accounts SET balance = balance - ? " +
                        "WHERE account_number = ? AND balance >= ?";

        String creditSQL =
                "UPDATE accounts SET balance = balance + ? " +
                        "WHERE account_number = ?";

        try (Connection connection = DBConnection.getConnection()) {

            // Disable automatic commit
            connection.setAutoCommit(false);

            try {
                // STEP 1: Debit sender account
                try (PreparedStatement debitStatement =
                             connection.prepareStatement(debitSQL)) {

                    debitStatement.setDouble(1, amount);
                    debitStatement.setInt(2, fromAccount);
                    debitStatement.setDouble(3, amount);

                    int debitRows = debitStatement.executeUpdate();

                    if (debitRows != 1) {
                        throw new SQLException(
                                "Sender account not found or insufficient balance!"
                        );
                    }
                }

                // STEP 2: Credit receiver account
                try (PreparedStatement creditStatement =
                             connection.prepareStatement(creditSQL)) {

                    creditStatement.setDouble(1, amount);
                    creditStatement.setInt(2, toAccount);

                    int creditRows = creditStatement.executeUpdate();

                    if (creditRows != 1) {
                        throw new SQLException(
                                "Receiver account not found!"
                        );
                    }
                }

                // STEP 3: Save both changes
                connection.commit();

                System.out.println("Fund transfer successful!");
                System.out.println("Transferred Amount: " + amount);

            } catch (SQLException e) {

                // STEP 4: Cancel both changes
                connection.rollback();

                System.out.println("Transfer failed!");
                System.out.println("Reason: " + e.getMessage());
                System.out.println("Transaction rolled back!");
            }

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

}
