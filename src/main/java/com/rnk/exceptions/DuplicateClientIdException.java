package com.rnk.exceptions;

public class DuplicateClientIdException extends ClientManagerException{

    public DuplicateClientIdException(String message) {
        super(message);
    }

    public DuplicateClientIdException(String message, Throwable cause) {
        super(message, cause);
    }
}
