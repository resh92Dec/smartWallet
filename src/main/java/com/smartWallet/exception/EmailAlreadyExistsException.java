package com.smartWallet.exception;

public class EmailAlreadyExistsException extends RuntimeException{

    public EmailAlreadyExistsException(String message)
    {
        super(message);
    }

}
