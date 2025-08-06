package com.rnk.transactions;


import java.util.List;

public class TotalAmountKPI implements TransactionKPI{

    @Override
    public double calculate(TransactionService transactionService) {
        return transactionService.getTransactions().values().stream()
                .flatMap(List::stream)
                .mapToDouble(Transaction::getAmount)
                .sum();
    }
}
