package com.rnk.transactions;

@FunctionalInterface
public interface TransactionSpecification {
    boolean isFilteredBy(Transaction transaction);
}
