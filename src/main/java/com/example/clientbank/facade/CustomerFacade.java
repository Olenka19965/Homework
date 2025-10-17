package com.example.clientbank.facade;

import com.example.clientbank.dto.AccountRequest;
import com.example.clientbank.dto.CustomerRequest;
import com.example.clientbank.dto.CustomerResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CustomerFacade {
    Page<CustomerResponse> getAllCustomers(Pageable pageable);
    CustomerResponse getCustomerById(Long id);
    CustomerResponse createCustomer(CustomerRequest request);
    CustomerResponse updateCustomer(Long id, CustomerRequest request);
    boolean deleteCustomer(Long id);
    Object createAccountForCustomer(Long customerId, AccountRequest request);
    boolean deleteAccountFromCustomer(Long customerId, Long accountId);
}
