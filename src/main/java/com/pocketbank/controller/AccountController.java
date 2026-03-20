package com.pocketbank.controller;

import com.pocketbank.model.Account;
import com.pocketbank.model.Transaction;
import com.pocketbank.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    @Autowired
    private AccountService accountService;


    @PostMapping("/create")
    public ResponseEntity<?> createAccount(@RequestBody Map<String, String> body) {

        String ownerName   = body.get("ownerName");
        String accountType = body.get("accountType");

        if (ownerName == null || ownerName.trim().isEmpty()) {
            return ResponseEntity.badRequest().body("ownerName is required");
        }
        if (accountType == null || accountType.trim().isEmpty()) {
            return ResponseEntity.badRequest().body("accountType is required (SAVINGS or CURRENT)");
        }
        Account created = accountService.createAccount(ownerName, accountType);
        return ResponseEntity.ok(created);
    }

    @GetMapping("/all")
    public ResponseEntity<List<Account>> getAllAccounts() {
        List<Account> accounts = accountService.getAllAccounts();
        return ResponseEntity.ok(accounts);
    }
    @GetMapping("/{accountNumber}")
    public ResponseEntity<?> getAccount(@PathVariable String accountNumber) {
        Account account = accountService.getAccountByNumber(accountNumber);

        if (account == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(account);
    }

    @GetMapping("/balance/{accountNumber}")
    public ResponseEntity<String> checkBalance(@PathVariable String accountNumber) {
        String result = accountService.checkBalance(accountNumber);
        return ResponseEntity.ok(result);
    }

    @PostMapping("/deposit")
    public ResponseEntity<String> deposit(@RequestBody Map<String, String> body) {

        String accountNumber = body.get("accountNumber");
        String amountStr     = body.get("amount");
        String note          = body.get("note");  // note is optional

        // Validate required fields
        if (accountNumber == null || amountStr == null) {
            return ResponseEntity.badRequest()
                    .body("accountNumber and amount are required");
        }

        // Convert amount from String to Double
        // The JSON body sends everything as String, we need a number
        Double amount;
        try {
            amount = Double.parseDouble(amountStr);
        } catch (NumberFormatException e) {
            // If someone sends "abc" as amount, this catches the error
            return ResponseEntity.badRequest().body("Amount must be a valid number");
        }

        String result = accountService.deposit(accountNumber, amount, note);

        // If result starts with "ERROR", send back HTTP 400
        if (result.startsWith("ERROR")) {
            return ResponseEntity.badRequest().body(result);
        }

        return ResponseEntity.ok(result);
    }

    @PostMapping("/withdraw")
    public ResponseEntity<String> withdraw(@RequestBody Map<String, String> body) {

        String accountNumber = body.get("accountNumber");
        String amountStr     = body.get("amount");
        String note          = body.get("note");

        if (accountNumber == null || amountStr == null) {
            return ResponseEntity.badRequest()
                    .body("accountNumber and amount are required");
        }

        Double amount;
        try {
            amount = Double.parseDouble(amountStr);
        } catch (NumberFormatException e) {
            return ResponseEntity.badRequest().body("Amount must be a valid number");
        }

        String result = accountService.withdraw(accountNumber, amount, note);

        if (result.startsWith("ERROR")) {
            return ResponseEntity.badRequest().body(result);
        }

        return ResponseEntity.ok(result);
    }

    @GetMapping("/history/{accountNumber}")
    public ResponseEntity<List<Transaction>> getHistory(
            @PathVariable String accountNumber) {

        List<Transaction> history =
                accountService.getTransactionHistory(accountNumber);

        return ResponseEntity.ok(history);
    }

    @GetMapping("/search")
    public ResponseEntity<List<Account>> searchByName(
            @RequestParam String name) {

        List<Account> results = accountService.searchByName(name);
        return ResponseEntity.ok(results);
    }
}
