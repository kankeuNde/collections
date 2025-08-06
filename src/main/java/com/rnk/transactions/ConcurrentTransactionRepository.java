package com.rnk.transactions;

import com.rnk.exceptions.NonExistingUserException;
import com.rnk.exceptions.TransactionManagerException;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class ConcurrentTransactionRepository implements ITransactionRepository{

    private final ConcurrentMap<Long, CopyOnWriteArrayList<Transaction>>
            transactions = new ConcurrentHashMap<>();
    @Override
    public void addTransaction(long cliendId, Transaction transaction) {
        transactions.computeIfAbsent(cliendId, k -> new CopyOnWriteArrayList<>()).add(transaction);
    }

    @Override
    public List<Transaction> getTransactionsForClient(long clientId) {
        return Collections.unmodifiableList(transactions.getOrDefault(clientId, new CopyOnWriteArrayList<>()));
    }

    @Override
    public void removeTransactionsForClient(long clientId) throws TransactionManagerException {
        if(transactions.remove(clientId) == null){
            throw new NonExistingUserException("No transactions found for client id "+clientId);
        }
    }
}
