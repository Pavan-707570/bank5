package com.example.BankApplication.Exception;

public class IdWIllNotExistException extends RuntimeException{
    public IdWIllNotExistException(String message)
    {
        super(message);
    }
}
