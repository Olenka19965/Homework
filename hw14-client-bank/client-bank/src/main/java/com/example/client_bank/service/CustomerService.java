package com.example.client_bank.service;
import com.example.client_bank.model.Customer;
import com.example.client_bank.model.Account;
import java.util.List;

public interface CustomerService {
    Customer createCustomer(String name, String email, Integer age);
    Customer updateCustomer(Long id, String name, String email, Integer age);
    boolean deleteCustomer(Long id);
    Customer getCustomerById(Long id);
    List<Customer> getAllCustomers();
    Account createAccountForCustomer(Long customerId, Account account);
    boolean deleteAccountFromCustomer(Long customerId, Long accountId);
}
