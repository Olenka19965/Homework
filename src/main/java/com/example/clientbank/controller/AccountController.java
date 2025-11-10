package com.example.clientbank.controller;

import com.example.clientbank.dto.AccountRequest;
import com.example.clientbank.dto.AccountResponse;
import com.example.clientbank.facade.AccountFacade;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/accounts")
@Validated
public class AccountController {

    private final AccountFacade accountFacade;

    public AccountController(AccountFacade accountFacade) {
        this.accountFacade = accountFacade;
    }

    @GetMapping
    public ResponseEntity<List<AccountResponse>> getAllAccounts() {
        log.info("Fetching all accounts");
        return ResponseEntity.ok(accountFacade.getAllAccounts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AccountResponse> getAccountById(@PathVariable Long id) {
        log.info("Fetching account with id: {}", id);
        return ResponseEntity.ok(accountFacade.getAccountById(id));
    }

    @PostMapping
    public ResponseEntity<AccountResponse> createAccount(@RequestBody @Valid AccountRequest request) {
        log.info("Creating account with number: {}", request.getNumber());
        return ResponseEntity.ok(accountFacade.createAccount(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AccountResponse> updateAccount(
            @PathVariable Long id,
            @RequestBody @Valid AccountRequest request
    ) {
        log.info("Updating account with id: {}", id);
        return ResponseEntity.ok(accountFacade.updateAccount(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAccount(@PathVariable Long id) {
        log.info("Deleting account with id: {}", id);
        boolean deleted = accountFacade.deleteAccount(id);
        return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}

