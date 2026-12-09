
package com.banking.strategy;

import com.banking.entity.Transaction;

public interface TransactionStrategy {

    Transaction execute(
            Long senderAccountId,
            Long receiverAccountId,
            double amount
    );
}
