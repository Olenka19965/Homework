package com.example.client_bank.service;

import com.example.client_bank.model.Account;
import com.example.client_bank.repository.AccountRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;

    public AccountServiceImpl(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Override
    public Account getAccountById(Long id) {
        return accountRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Account not found with id " + id));
    }

    @Override
    public Account getAccountByNumber(String number) {
        return accountRepository.findByNumber(number)
                .orElseThrow(() -> new NoSuchElementException("Account not found with number " + number));
    }

    @Override
    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    @Override
    public Account deposit(String number, Double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
        Account account = getAccountByNumber(number);
        account.setBalance(account.getBalance() + amount);
        return accountRepository.save(account);
    }

    @Override
    public Account withdraw(String number, Double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
        Account account = getAccountByNumber(number);
        if (account.getBalance() < amount) {
            throw new IllegalStateException("Insufficient funds");
        }
        account.setBalance(account.getBalance() - amount);
        return accountRepository.save(account);
    }

    @Override
    public void transfer(String fromNumber, String toNumber, Double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
        Account from = getAccountByNumber(fromNumber);
        Account to = getAccountByNumber(toNumber);
        if (from.getBalance() < amount) {
            throw new IllegalStateException("Insufficient funds");
        }
        from.setBalance(from.getBalance() - amount);
        to.setBalance(to.getBalance() + amount);
        accountRepository.save(from);
        accountRepository.save(to);
    }
}
