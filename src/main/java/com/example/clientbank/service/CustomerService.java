package com.example.clientbank.service;
import com.example.clientbank.model.Customer;
import com.example.clientbank.model.Account;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;


public interface CustomerService {
    Customer saveCustomer(Customer customer);
    Customer updateCustomer(Long id, Customer customer);
    boolean deleteCustomer(Long id);
    Customer getCustomerById(Long id);
    Page<Customer> getAllCustomers(Pageable pageable);
    Account createAccountForCustomer(Long customerId, Account account);
    boolean deleteAccountFromCustomer(Long customerId, Long accountId);
}
