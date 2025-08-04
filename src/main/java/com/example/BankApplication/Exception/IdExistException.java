package com.example.BankApplication.Exception;

public class IdExistException extends RuntimeException {
    public IdExistException(String msg)
    {
        super(msg);
    }
}
