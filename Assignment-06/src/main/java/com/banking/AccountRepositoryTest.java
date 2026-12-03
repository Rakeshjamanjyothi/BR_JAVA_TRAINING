
package com.banking;

import com.banking.model.BankAccount;
import com.banking.repository.AccountRepository;

public class AccountRepositoryTest {

    public static void main(String[] args) {

        AccountRepository repository = new AccountRepository();

        // CREATE: Insert a new account
        BankAccount account =
                new BankAccount(106, "Kiran", 4000.00);

        //repository.saveAccount(account);

        // READ: Retrieve all accounts
       // repository.updateAccount(106, 6000.00);

        //repository.deleteAccount(106);

        // Transfer 1000 from Rakesh to Rahul
        //repository.transferFunds(101, 102, 1000.00);

        // Transfer 1000 from account 101 to invalid account 999
        repository.transferFunds(101, 999, 1000.00);
        repository.readAccount();
    }
}
