package com.example.client_bank.dao;

import com.example.client_bank.model.Account;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Repository
public class AccountDaoImpl implements Dao<Account> {
    private final List<Account> storage = Collections.synchronizedList(new ArrayList<>());
    private final AtomicLong idGenerator = new AtomicLong(0);

    @Override
    public Account save(Account account) {
        if (account == null) throw new IllegalArgumentException("account is null");
        synchronized (storage) {
            if (account.getNumber() == null || account.getNumber().isEmpty()) {
                account.setNumber(UUID.randomUUID().toString());
            }

            if (account.getId() == null) {
                long id = idGenerator.incrementAndGet();
                account.setId(id);
                if (account.getBalance() == null) account.setBalance(0.0);
                storage.add(account);
                return account;
            }

            for (int i = 0; i < storage.size(); i++) {
                Account existing = storage.get(i);
                if (Objects.equals(existing.getId(), account.getId())) {
                    storage.set(i, account);
                    return account;
                }
            }
            throw new NoSuchElementException("Account not found for update, id=" + account.getId());
        }
    }

    @Override
    public boolean delete(Account account) {
        if (account == null) return false;
        synchronized (storage) {
            if (account.getId() != null) {
                return deleteById(account.getId());
            } else {
                return storage.remove(account);
            }
        }
    }

    @Override
    public void deleteAll(List<Account> entities) {
        if (entities == null || entities.isEmpty()) return;
        synchronized (storage) {
            Set<Long> ids = entities.stream()
                    .map(Account::getId)
                    .filter(Objects::nonNull)
                    .collect(Collectors.toSet());
            storage.removeIf(a -> ids.contains(a.getId()));
        }
    }

    @Override
    public void saveAll(List<Account> entities) {
        if (entities == null || entities.isEmpty()) return;
        for (Account a : entities) save(a);
    }

    @Override
    public List<Account> findAll() {
        synchronized (storage) {
            return new ArrayList<>(storage);
        }
    }

    @Override
    public boolean deleteById(long id) {
        synchronized (storage) {
            return storage.removeIf(a -> Objects.equals(a.getId(), id));
        }
    }

    @Override
    public Account getOne(long id) {
        synchronized (storage) {
            return storage.stream()
                    .filter(a -> Objects.equals(a.getId(), id))
                    .findFirst()
                    .orElseThrow(() -> new NoSuchElementException("Account not found, id=" + id));
        }
    }

    public Optional<Account> findByNumber(String number) {
        if (number == null) return Optional.empty();
        synchronized (storage) {
            return storage.stream()
                    .filter(a -> number.equals(a.getNumber()))
                    .findFirst();
        }
    }

    public List<Account> findByCustomerId(Long customerId) {
        if (customerId == null) return Collections.emptyList();
        synchronized (storage) {
            List<Account> result = new ArrayList<>();
            for (Account a : storage) {
                if (a.getCustomer() != null && Objects.equals(a.getCustomer().getId(), customerId)) {
                    result.add(a);
                }
            }
            return result;
        }
    }
}