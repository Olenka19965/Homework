package com.example.client_bank.controller;

import com.example.client_bank.model.Account;
import com.example.client_bank.service.AccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;}

    @GetMapping
    public ResponseEntity<List<Account>> getAllAccounts() {
        return ResponseEntity.ok(accountService.getAllAccounts());}

    @GetMapping("/{id}")
    public ResponseEntity<Account> getAccountById(@PathVariable Long id) {
        return ResponseEntity.ok(accountService.getAccountById(id));}

    @GetMapping("/number/{number}")
    public ResponseEntity<Account> getAccountByNumber(@PathVariable String number) {
        return ResponseEntity.ok(accountService.getAccountByNumber(number));}

    @PostMapping("/deposit")
    public ResponseEntity<Account> deposit(
            @RequestParam String number,
            @RequestParam Double amount
    ) {Account updated = accountService.deposit(number, amount);
        return ResponseEntity.ok(updated);
    }

    @PostMapping("/withdraw")
    public ResponseEntity<Account> withdraw(
            @RequestParam String number,
            @RequestParam Double amount
    ) {Account updated = accountService.withdraw(number, amount);
        return ResponseEntity.ok(updated);
    }

    @PostMapping("/transfer")
    public ResponseEntity<String> transfer(
            @RequestParam String fromNumber,
            @RequestParam String toNumber,
            @RequestParam Double amount
    ) {accountService.transfer(fromNumber, toNumber, amount);
        return ResponseEntity.ok("Transfer successful from " + fromNumber + " to " + toNumber);
    }
}

