package com.pocketbank.service;

import com.pocketbank.model.Account;
import com.pocketbank.model.Transaction;
import com.pocketbank.repository.AccountRepository;
import com.pocketbank.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;


@Service
public class AccountService {

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    public Account createAccount(String ownerName, String accountType) {

        String accNumber = "PB" + (System.currentTimeMillis() % 9000 + 1000);

        Optional<Account> existing = accountRepository.findByAccountNumber(accNumber);
        if (existing.isPresent()) {
            accNumber = accNumber + System.currentTimeMillis() % 100;
        }
        Account newAccount = new Account(ownerName, accNumber, 0.0, accountType);

        return accountRepository.save(newAccount);
    }

    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    public Account getAccountByNumber(String accountNumber) {
        return accountRepository.findByAccountNumber(accountNumber).orElse(null);
    }

    public String deposit(String accountNumber, Double amount, String note) {

        if (amount <= 0) {
            return "ERROR: Deposit amount must be greater than zero";
        }

        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElse(null);

        if (account == null) {
            return "ERROR: Account not found - " + accountNumber;
        }


        Double newBalance = account.getBalance() + amount;
        account.setBalance(newBalance);
        accountRepository.save(account);


        Transaction txn = new Transaction(
                accountNumber,
                "DEPOSIT",
                amount,
                newBalance,
                note
        );
        transactionRepository.save(txn);

        // Return success message
        return "SUCCESS: Deposited ₹" + amount + " | New Balance: ₹" + newBalance;
    }


    public String withdraw(String accountNumber, Double amount, String note) {

        if (amount <= 0) {
            return "ERROR: Withdrawal amount must be greater than zero";
        }

        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElse(null);

        if (account == null) {
            return "ERROR: Account not found - " + accountNumber;
        }


        if (amount > account.getBalance()) {
            return "ERROR: Insufficient balance. Available: ₹" + account.getBalance();
        }

        Double newBalance = account.getBalance() - amount;
        account.setBalance(newBalance);

        accountRepository.save(account);

        Transaction txn = new Transaction(
                accountNumber,
                "WITHDRAWAL",
                amount,
                newBalance,
                note
        );
        transactionRepository.save(txn);

        return "SUCCESS: Withdrew ₹" + amount + " | Remaining Balance: ₹" + newBalance;
    }


    public List<Transaction> getTransactionHistory(String accountNumber) {
        // Returns all transactions, latest first (newest on top)
        return transactionRepository
                .findByAccountNumberOrderByTransactionTimeDesc(accountNumber);
    }

    public String checkBalance(String accountNumber) {
        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElse(null);

        if (account == null) {
            return "ERROR: Account not found";
        }

        // Return a nice readable balance message
        return "Account: " + accountNumber
                + " | Owner: " + account.getOwnerName()
                + " | Balance: ₹" + account.getBalance();
    }

    public List<Account> searchByName(String name) {
        return accountRepository.findByOwnerNameContainingIgnoreCase(name);
    }
}
