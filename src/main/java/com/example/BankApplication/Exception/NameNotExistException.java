package com.example.BankApplication.Exception;

public class NameNotExistException extends RuntimeException {
    public NameNotExistException(String msg)
    {
        super(msg);
    }
}
