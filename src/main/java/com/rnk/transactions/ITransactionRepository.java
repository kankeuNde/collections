package com.rnk.transactions;

import com.rnk.exceptions.TransactionManagerException;

import java.util.List;

public interface ITransactionRepository {
    void addTransaction(long cliendId, Transaction transaction);
    List<Transaction> getTransactionsForClient(long cliendId);
    void removeTransactionsForClient(long clientId) throws TransactionManagerException;
}
