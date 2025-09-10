package com.example.client_bank.service;

import com.example.client_bank.dao.AccountDaoImpl;
import com.example.client_bank.dao.CustomerDaoImpl;
import com.example.client_bank.model.Account;
import com.example.client_bank.model.Customer;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
@Service
public class CustomerServiceImpl implements CustomerService{
    private final CustomerDaoImpl customerDao;
    private final AccountDaoImpl accountDao;

    public CustomerServiceImpl(CustomerDaoImpl customerDao, AccountDaoImpl accountDao) {
        this.customerDao = customerDao;
        this.accountDao = accountDao;
    }
    @Override
    public Customer createCustomer(String name, String email, Integer age) {
        Customer customer = new Customer(name, email, age);
        return customerDao.save(customer);
    }

    @Override
    public Customer updateCustomer(Long id, String name, String email, Integer age) {
        Customer existing = customerDao.getOne(id);
        existing.setName(name);
        existing.setEmail(email);
        existing.setAge(age);
        return customerDao.save(existing);
    }

    @Override
    public boolean deleteCustomer(Long id) {
        return customerDao.deleteById(id);
    }

    @Override
    public Customer getCustomerById(Long id) {
        return customerDao.getOne(id);
    }

    @Override
    public List<Customer> getAllCustomers() {
        return customerDao.findAll();
    }

    @Override
    public Account createAccountForCustomer(Long customerId, Account account) {
        Customer customer = customerDao.getOne(customerId);
        account.setCustomer(customer);
        accountDao.save(account);
        customer.getAccounts().add(account);
        customerDao.save(customer);
        return account;
    }

    @Override
    public boolean deleteAccountFromCustomer(Long customerId, Long accountId) {
        Customer customer = customerDao.getOne(customerId);
        Account account = accountDao.getOne(accountId);

        if (!customer.getAccounts().remove(account)) {
            throw new NoSuchElementException("Account not found for customer");
        }
        accountDao.delete(account);
        customerDao.save(customer);
        return true;
    }
}
