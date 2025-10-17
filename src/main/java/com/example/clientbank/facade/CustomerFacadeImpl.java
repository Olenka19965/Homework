package com.example.clientbank.facade;

import com.example.clientbank.dto.*;
import com.example.clientbank.model.Account;
import com.example.clientbank.model.Customer;
import com.example.clientbank.service.CustomerService;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class CustomerFacadeImpl implements CustomerFacade {
    private final CustomerService customerService;
    private final ModelMapper mapper;

    public CustomerFacadeImpl(CustomerService customerService, ModelMapper mapper) {
        this.customerService = customerService;
        this.mapper = mapper;
    }
    @Override
    public Page<CustomerResponse> getAllCustomers(Pageable pageable) {
        return customerService.getAllCustomers(pageable)
                .map(customer -> mapper.map(customer, CustomerResponse.class));
    }
    @Override
    public CustomerResponse getCustomerById(Long id) {
        Customer customer = customerService.getCustomerById(id);
        return mapper.map(customer, CustomerResponse.class);
    }
    @Override
    public CustomerResponse createCustomer(CustomerRequest request) {
        Customer entity = mapper.map(request, Customer.class);
        Customer saved = customerService.saveCustomer(entity);
        return mapper.map(saved, CustomerResponse.class);
    }
    @Override
    public CustomerResponse updateCustomer(Long id, CustomerRequest request) {
        Customer entity = mapper.map(request, Customer.class);
        Customer updated = customerService.updateCustomer(id, entity);
        return mapper.map(updated, CustomerResponse.class);
    }
    @Override
    public boolean deleteCustomer(Long id) {
        return customerService.deleteCustomer(id);
    }
    @Override
    public Object createAccountForCustomer(Long id, AccountRequest request) {
        Account account = mapper.map(request, Account.class);
        Account created = customerService.createAccountForCustomer(id, account);
        return mapper.map(created, Object.class);
    }
    @Override
    public boolean deleteAccountFromCustomer(Long id, Long accountId) {
        return customerService.deleteAccountFromCustomer(id, accountId);
    }
}
