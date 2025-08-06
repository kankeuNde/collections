package com.rnk.filters;

import com.rnk.transactions.Transaction;
import com.rnk.transactions.TransactionSpecification;

import java.time.LocalDateTime;

public class DateTransactionSpecification implements TransactionSpecification {
    LocalDateTime dateTime;

    public DateTransactionSpecification(LocalDateTime dateTime){
        this.dateTime = dateTime;
    }

    @Override
    public boolean isFilteredBy(Transaction transaction) {
        return transaction != null
                && transaction.getDateTimeTransaction() != null
                && transaction.getDateTimeTransaction().isBefore(dateTime);
    }
}
