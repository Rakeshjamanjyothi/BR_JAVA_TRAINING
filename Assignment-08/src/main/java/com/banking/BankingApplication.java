
package com.banking;

import com.banking.service.FundTransferService;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class BankingApplication implements CommandLineRunner {

    private final FundTransferService fundTransferService;

    public BankingApplication(FundTransferService fundTransferService) {
        this.fundTransferService = fundTransferService;
    }

    public static void main(String[] args) {

        ConfigurableApplicationContext context =
                SpringApplication.run(BankingApplication.class, args);

        context.close();
    }

    @Override
    public void run(String... args) {

        System.out.println("\n===== BANKING APPLICATION STARTED =====");

        fundTransferService.transferFunds(101, 102, 2000.00);
        //fundTransferService.transferFunds(101, 102, 0);
        //fundTransferService.transferFunds(101, 101, 1000);

        System.out.println("\n===== BANKING APPLICATION FINISHED =====");
    }
}
