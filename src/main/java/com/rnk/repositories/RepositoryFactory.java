package com.rnk.repositories;

import com.rnk.transactions.ConcurrentTransactionRepository;
import com.rnk.transactions.ITransactionRepository;

public class RepositoryFactory {
    public static IClientRepository createClientRepository(boolean concurrent){
        if (concurrent) {
            return new ConcurrentClientRepository();
        } else {
            return null;//return new ClientRepository();
        }
    }

    public static ITransactionRepository createTransactionRepository(boolean concurrent){
        if (concurrent) {
            return new ConcurrentTransactionRepository();
        } else {
            return null; // return new TransactionService();
        }
    }
}
