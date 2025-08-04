package com.example.BankApplication.Exception;

public class AccountNameNotExistException extends RuntimeException{
    public AccountNameNotExistException(String msg)
    {
        super(msg);
    }
}
