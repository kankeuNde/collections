package com.rnk.transactions;

@FunctionalInterface
public interface TransactionKPI {
    double calculate(TransactionService transactionService);
}
