package com.example.clientbank.service;

import com.example.clientbank.dto.AccountRequest;
import com.example.clientbank.model.Account;
import java.util.List;

public interface AccountService {
    List<Account> getAllAccounts();
    Account getAccountById(Long id);
    Account getAccountByNumber(String number);
    Account saveAccount(Account account);
    Account updateAccount(Long id, AccountRequest request);
    boolean deleteAccount(Long id);
    Account deposit(String number, Double amount);
    Account withdraw(String number, Double amount);
    void transfer(String fromNumber, String toNumber, Double amount);
}
