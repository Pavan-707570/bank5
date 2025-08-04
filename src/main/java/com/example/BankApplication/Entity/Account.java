package com.example.BankApplication.Entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.*;

@Entity
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Size(min = 3, max = 20, message = "Name must be between 3 and 20 characters")
    @Column(name = "AccountName")
    private String accountName;

    @NotBlank(message = "Iban is not Blank")
    @Column(name = "Iban")
    private String iban;

    @NotBlank(message = "accountType is not Blank")
    @Column(name = "AccountType")
    private String accountType;

    private double balance;

    @JsonBackReference
    @ManyToMany(mappedBy = "accounts", cascade = CascadeType.ALL)
    private Set<BankUser> bankUsers;

    @JsonManagedReference
    @OneToMany(mappedBy = "account", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Card> cards;

    @OneToMany(mappedBy = "account", cascade = CascadeType.ALL)
    private List<Transaction> transactions;

    public Set<BankUser> getBankUsers() {
        return bankUsers;
    }

    public void setBankUsers(Set<BankUser> bankUsers) {
        this.bankUsers = bankUsers;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getAccountName() {
        return accountName;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }

    public String getIban() {
        return iban;
    }

    public void setIban(String iban) {
        this.iban = iban;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public Set<Card> getCards() {
        return cards;
    }

    public void setCards(Set<Card> cards) {
        this.cards = cards;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public void setTransactions(List<Transaction> transactions) {
        this.transactions = transactions;
    }

    public Account(long id, String accountName, String iban, String accountType, double balance, Set<BankUser> bankUsers, Set<Card> cards, List<Transaction> transactions) {
        this.id = id;
        this.accountName = accountName;
        this.iban = iban;
        this.accountType = accountType;
        this.balance = balance;
        this.bankUsers = bankUsers;
        this.cards = cards;
        this.transactions = transactions;
    }

    public Account() {
    }
}
