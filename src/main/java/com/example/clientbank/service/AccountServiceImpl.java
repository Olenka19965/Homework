package com.example.clientbank.service;

import com.example.clientbank.dto.AccountRequest;
import com.example.clientbank.model.Account;
import com.example.clientbank.repository.AccountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;
    private final AccountNotificationService notificationService;

    public AccountServiceImpl(AccountRepository accountRepository,
                              AccountNotificationService notificationService) {
        this.accountRepository = accountRepository;
        this.notificationService = notificationService;
    }

    @Override
    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    @Override
    public Account getAccountById(Long id) {
        return accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found with id: " + id));
    }

    @Override
    public Account getAccountByNumber(String number) {
        return accountRepository.findByNumber(number)
                .orElseThrow(() -> new RuntimeException("Account not found with number: " + number));
    }

    @Override
    public Account saveAccount(Account account) {
        return accountRepository.save(account);
    }

    @Override
    public Account updateAccount(Long id, AccountRequest request) {
        Account account = getAccountById(id);
        if (request.getNumber() != null) {
            account.setNumber(request.getNumber());
        }
        if (request.getBalance() != null) {
            account.setBalance(request.getBalance());
        }
        Account updated = accountRepository.save(account);
        notificationService.notifyAccountChange(updated, "update");
        return updated;
    }

    @Override
    public boolean deleteAccount(Long id) {
        if (accountRepository.existsById(id)) {
            accountRepository.deleteById(id);
            // Повідомлення не надсилається, бо об'єкт видалено
            return true;
        }
        return false;
    }

    @Override
    public Account deposit(String number, Double amount) {
        Account account = getAccountByNumber(number);
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        account.setBalance(account.getBalance() + amount);
        Account updated = accountRepository.save(account);
        notificationService.notifyAccountChange(updated, "deposit");
        return updated;
    }

    @Override
    public Account withdraw(String number, Double amount) {
        Account account = getAccountByNumber(number);
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdraw amount must be positive");
        }
        if (account.getBalance() < amount) {
            throw new IllegalArgumentException("Insufficient balance");
        }
        account.setBalance(account.getBalance() - amount);
        Account updated = accountRepository.save(account);
        notificationService.notifyAccountChange(updated, "withdraw");
        return updated;
    }

    @Override
    public void transfer(String fromNumber, String toNumber, Double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Transfer amount must be positive");
        }
        Account from = getAccountByNumber(fromNumber);
        Account to = getAccountByNumber(toNumber);
        if (from.getBalance() < amount) {
            throw new IllegalArgumentException("Insufficient funds on source account");
        }
        from.setBalance(from.getBalance() - amount);
        to.setBalance(to.getBalance() + amount);
        accountRepository.save(from);
        accountRepository.save(to);
        notificationService.notifyAccountChange(from, "transfer-out");
        notificationService.notifyAccountChange(to, "transfer-in");
    }
}

