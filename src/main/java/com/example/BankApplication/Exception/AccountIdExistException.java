package com.example.BankApplication.Exception;

public class AccountIdExistException extends RuntimeException{
    public AccountIdExistException(String msg)
    {
        super(msg);
    }
}
