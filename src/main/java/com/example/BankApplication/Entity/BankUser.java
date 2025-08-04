package com.example.BankApplication.Entity;

//import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
//import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;

import java.util.Set;

@Entity
@Table(name="bankUser")
public class BankUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @NotBlank(message = "name is mandatory")
    @Column(name="Name")
    private String name;
    @NotBlank(message = "Initial is mandatory")
    @Column(name="Surname")
    private String surname;
    @NotBlank(message = "Initial is mandatory")
    @Column(name="TaxId")
    private String taxId;

    @JsonManagedReference
    @OneToMany(mappedBy = "bankUser", fetch = FetchType.LAZY)
    @JsonIgnore
    private Set<Card> card;
    @ManyToMany
    @JsonIgnore
    @JoinTable(
            name = "user_account",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "account_id"))
    private Set<Account>accounts;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getTaxId() {
        return taxId;
    }

    public void setTaxId(String taxId) {
        this.taxId = taxId;
    }

    public Set<Card> getCard() {
        return card;
    }

    public void setCard(Set<Card> card) {
        this.card = card;
    }

    public Set<Account> getAccounts() {
        return accounts;
    }

    public void setAccounts(Set<Account> accounts) {
        this.accounts = accounts;
    }
    public BankUser(long id, String name, String surname, String taxId, Set<Card> card, Set<Account> accounts) {
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.taxId = taxId;
        this.card = card;
        this.accounts = accounts;
    }
    public BankUser() {
    }
}
