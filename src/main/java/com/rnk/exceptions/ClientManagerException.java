package com.rnk.exceptions;

public abstract class ClientManagerException extends Exception{
    public ClientManagerException(String message){
        super(message);
    }
    public ClientManagerException(String message, Throwable cause){
        super(message);
    }
}
