package com.pocketbank.model;

import jakarta.persistence.*;

@Entity
@Table(name = "accounts")
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(nullable = false)
    private String ownerName;

    @Column(nullable = false, unique = true)
    private String accountNumber;

    @Column(nullable = false)
    private Double balance;

    @Column(nullable = false)
    private String accountType;

    public Account() {}

    public Account(String ownerName, String accountNumber,
                   Double balance, String accountType) {
        this.ownerName     = ownerName;
        this.accountNumber = accountNumber;
        this.balance       = balance;
        this.accountType   = accountType;
    }

    public Long getId()                     { return id; }
    public void setId(Long id)              { this.id = id; }

    public String getOwnerName()            { return ownerName; }
    public void setOwnerName(String n)      { this.ownerName = n; }

    public String getAccountNumber()        { return accountNumber; }
    public void setAccountNumber(String n)  { this.accountNumber = n; }

    public Double getBalance()              { return balance; }
    public void setBalance(Double b)        { this.balance = b; }

    public String getAccountType()          { return accountType; }
    public void setAccountType(String t)    { this.accountType = t; }
}
