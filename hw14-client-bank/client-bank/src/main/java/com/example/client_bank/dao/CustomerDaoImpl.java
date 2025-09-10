package com.example.client_bank.dao;

import com.example.client_bank.model.Customer;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Repository
public class CustomerDaoImpl implements Dao<Customer>{

    private final List<Customer> storage = Collections.synchronizedList(new ArrayList<>());
    private final AtomicLong idGenerator = new AtomicLong(0);

    @Override
    public Customer save(Customer customer) {
        if (customer == null) throw new IllegalArgumentException("customer is null");

        synchronized (storage) {
            if (customer.getId() == null) {
                long id = idGenerator.incrementAndGet();
                customer.setId(id);
                if (customer.getAccounts() == null) customer.setAccounts(new ArrayList<>());
                storage.add(customer);
                return customer;
            }
            for (int i = 0; i < storage.size(); i++) {
                Customer existing = storage.get(i);
                if (Objects.equals(existing.getId(), customer.getId())) {
                    storage.set(i, customer);
                    return customer;
                }
            }
            throw new NoSuchElementException("Customer not found for update, id=" + customer.getId());
        }
    }

    @Override
    public boolean delete(Customer customer) {
        if (customer == null) return false;
        synchronized (storage) {
            if (customer.getId() != null) {
                return deleteById(customer.getId());
            } else {
                return storage.remove(customer);
            }
        }
    }

    @Override
    public void deleteAll(List<Customer> entities) {
        if (entities == null || entities.isEmpty()) return;
        synchronized (storage) {
            Set<Long> ids = entities.stream()
                    .map(Customer::getId)
                    .filter(Objects::nonNull)
                    .collect(Collectors.toSet());
            storage.removeIf(c -> ids.contains(c.getId()));
        }
    }

    @Override
    public void saveAll(List<Customer> entities) {
        if (entities == null || entities.isEmpty()) return;
        for (Customer c : entities) save(c);
    }

    @Override
    public List<Customer> findAll() {
        synchronized (storage) {
            return new ArrayList<>(storage); // повертаємо копію
        }
    }

    @Override
    public boolean deleteById(long id) {
        synchronized (storage) {
            return storage.removeIf(c -> Objects.equals(c.getId(), id));
        }
    }

    @Override
    public Customer getOne(long id) {
        synchronized (storage) {
            return storage.stream()
                    .filter(c -> Objects.equals(c.getId(), id))
                    .findFirst()
                    .orElseThrow(() -> new NoSuchElementException("Customer not found, id=" + id));
        }
    }
    public Optional<Customer> findByEmail(String email) {
        if (email == null) return Optional.empty();
        synchronized (storage) {
            return storage.stream()
                    .filter(c -> email.equals(c.getEmail()))
                    .findFirst();
        }
    }
}
