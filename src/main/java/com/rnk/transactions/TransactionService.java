package com.rnk.transactions;

import com.rnk.exceptions.NonExistingUserException;
import com.rnk.exceptions.TransactionManagerException;

import java.util.*;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TransactionService {
    private final Map<Long, List<Transaction>> transactions;
    private static Logger logger = LoggerFactory.getLogger(TransactionService.class);

    public TransactionService(){
        this.transactions = new HashMap<>();
    }

    /***
     * adds transaction to the list of transactions accordingly to the user's id
     * @param userId represents the ID of the current user
     * @param transaction represents the transaction to add to the Map
     */
    public void addTransaction(long userId, Transaction transaction) {
        List<Transaction> list_of_transactions_of_user_id = transactions.getOrDefault(userId, new ArrayList<>());
        list_of_transactions_of_user_id.add(transaction);
        transactions.put(userId, list_of_transactions_of_user_id);
    }

    /***
     *
     * @return read-only Map
     */
    public Map<Long, List<Transaction>> getTransactions(){
        return Collections.unmodifiableMap(transactions);
    }

    /**
     * Get the list of transactions of a user given his ID
     * @param userId ID of the user
     * @return List of Transaction
     */
    public List<Transaction> getTransactionUser(long userId) {
        List<Transaction> list_of_transactions_of_user_id = transactions.getOrDefault(userId, new ArrayList<>());
        return Collections.unmodifiableList(list_of_transactions_of_user_id);
    }

    /**
     * Deletes the transactions of a user given his ID
     * @param userId user's ID
     */
    public void deleteTransactions(long userId) throws TransactionManagerException {
        if(!transactions.containsKey(userId)) {
            logger.error("User with ID: {} does not exist", userId);
            throw new NonExistingUserException(String.format("User with ID: %d does not exist", userId));
        }
        transactions.remove(userId);
    }
}
