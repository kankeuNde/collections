package com.rnk.exceptions;

public class NonExistingClientException extends ClientManagerException{
    public NonExistingClientException(String message) {
        super(message);
    }

    public NonExistingClientException(String message, Throwable cause) {
        super(message, cause);
    }
}
