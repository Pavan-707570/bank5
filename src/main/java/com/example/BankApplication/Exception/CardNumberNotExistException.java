package com.example.BankApplication.Exception;

public class CardNumberNotExistException extends RuntimeException{
    public CardNumberNotExistException(String message)
    {
        super(message);
    }
}
