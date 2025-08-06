package com.rnk.exceptions;

public abstract class TransactionManagerException extends Exception{

    public TransactionManagerException(String message) {
        super(message);
    }
}
