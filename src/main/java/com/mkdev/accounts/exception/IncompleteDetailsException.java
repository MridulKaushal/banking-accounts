package com.mkdev.accounts.exception;

public class IncompleteDetailsException extends RuntimeException{

    public IncompleteDetailsException(String message){
        super(message);
    }
}
