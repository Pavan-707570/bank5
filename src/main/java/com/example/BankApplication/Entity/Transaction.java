package com.example.BankApplication.Entity;

import jakarta.persistence.*;
import com.example.BankApplication.Enum.TransactionType;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

@Entity
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @DecimalMax(value = "100000.00")
    private double amount;
    //@NotNull(message = "transactionType must not be null")
    @Enumerated(EnumType.STRING)
//    @NotNull
    private TransactionType transactionType;
   // @NotBlank(message = "this field is not empty")
    private String referenceNumber;
    private LocalDateTime transactionDate;
    @ManyToOne
    @JoinColumn(name = "account_id", nullable = false)
    private Account account;


    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public TransactionType getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(TransactionType transactionType) {
        this.transactionType = transactionType;
    }

    public String getReferenceNumber() {
        return referenceNumber;
    }

    public void setReferenceNumber(String referenceNumber) {
        this.referenceNumber = referenceNumber;
    }

    public Account getAccount() {
        return account;
    }

    public void setAccount(Account account) {
        this.account = account;
    }
    public void setTransactionDate(LocalDateTime transactionDate)
    {
        this.transactionDate=transactionDate;
    }
    public LocalDateTime getTransactionDate()
    {
        return transactionDate;
    }
    public Transaction(double amount, TransactionType transactionType, String referenceNumber, LocalDateTime transactionDate, Account account) {
        //this.id = id;
        this.amount = amount;
        this.transactionType = transactionType;
        this.referenceNumber = referenceNumber;
        this.transactionDate = transactionDate;
        this.account = account;
    }
    public Transaction() {
    }
}
