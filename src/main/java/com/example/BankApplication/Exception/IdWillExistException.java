package com.example.BankApplication.Exception;

public class IdWillExistException extends RuntimeException{
    public IdWillExistException(String message)
    {
        super(message);
    }
}
