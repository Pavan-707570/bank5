package com.example.BankApplication.Exception;

public class CardNumberExistException extends RuntimeException{
    public CardNumberExistException(String msg)
    {
        super(msg);
    }
}
