package com.rnk.exceptions;

public class NonExistingUserException extends TransactionManagerException{

    public NonExistingUserException(String message) {
        super(message);
    }
}
