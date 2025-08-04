package com.example.BankApplication.Exception;

public class IdNotExistException extends RuntimeException{
    public IdNotExistException(String message)
    {
        super(message);
    }
}
