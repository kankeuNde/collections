package com.rnk.exceptions;

public class EmptyTransactionServiceException extends TransactionManagerException {
    public EmptyTransactionServiceException(String message) {
        super(message);
    }
}
