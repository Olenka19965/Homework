package com.example.client_bank.service;

import com.example.client_bank.model.Account;

import java.util.List;

public interface AccountService {
    Account getAccountById(Long id);
    Account getAccountByNumber(String number);
    List<Account> getAllAccounts();

    Account deposit(String number, Double amount);
    Account withdraw(String number, Double amount);
    void transfer(String fromNumber, String toNumber, Double amount);
}
