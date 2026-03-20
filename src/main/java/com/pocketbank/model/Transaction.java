package com.pocketbank.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String accountNumber;

    @Column(nullable = false)
    private String type;

    @Column(nullable = false)
    private Double amount;

    @Column(nullable = false)
    private Double balanceAfter;

    @Column(nullable = false)
    private LocalDateTime transactionTime;

    private String note;

    public Transaction() {}

    public Transaction(String accountNumber, String type,
                       Double amount, Double balanceAfter, String note) {
        this.accountNumber   = accountNumber;
        this.type            = type;
        this.amount          = amount;
        this.balanceAfter    = balanceAfter;
        this.note            = note;
        this.transactionTime = LocalDateTime.now();
    }

    public Long getId()                         { return id; }
    public void setId(Long id)                  { this.id = id; }

    public String getAccountNumber()            { return accountNumber; }
    public void setAccountNumber(String a)      { this.accountNumber = a; }

    public String getType()                     { return type; }
    public void setType(String t)               { this.type = t; }

    public Double getAmount()                   { return amount; }
    public void setAmount(Double a)             { this.amount = a; }

    public Double getBalanceAfter()             { return balanceAfter; }
    public void setBalanceAfter(Double b)       { this.balanceAfter = b; }

    public LocalDateTime getTransactionTime()    { return transactionTime; }
    public void setTransactionTime(LocalDateTime t){ this.transactionTime = t; }

    public String getNote()                      { return note; }
    public void setNote(String n)                { this.note = n; }
}
