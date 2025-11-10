package com.example.clientbank.controller;

import com.example.clientbank.dto.AccountRequest;
import com.example.clientbank.dto.CustomerRequest;
import com.example.clientbank.dto.CustomerResponse;
import com.example.clientbank.facade.CustomerFacade;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/customers")
@Validated
public class CustomerController {

    private final CustomerFacade customerFacade;

    public CustomerController(CustomerFacade customerFacade) {
        this.customerFacade = customerFacade;
    }

    @GetMapping
    public ResponseEntity<Page<CustomerResponse>> getAllCustomers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        log.info("Fetching all customers - page: {}, size: {}", page, size);
        Page<CustomerResponse> result = customerFacade.getAllCustomers(PageRequest.of(page, size));
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomerResponse> getCustomerById(@PathVariable Long id) {
        log.info("Fetching customer with id: {}", id);
        return ResponseEntity.ok(customerFacade.getCustomerById(id));
    }

    @PostMapping
    public ResponseEntity<CustomerResponse> createCustomer(@RequestBody @Valid CustomerRequest request) {
        log.info("Creating customer with name: {}", request.getName());
        return ResponseEntity.ok(customerFacade.createCustomer(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CustomerResponse> updateCustomer(
            @PathVariable Long id,
            @RequestBody @Valid CustomerRequest request
    ) {
        log.info("Updating customer with id: {}", id);
        return ResponseEntity.ok(customerFacade.updateCustomer(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable Long id) {
        log.info("Deleting customer with id: {}", id);
        boolean deleted = customerFacade.deleteCustomer(id);
        return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    @PostMapping("/{id}/accounts")
    public ResponseEntity<?> createAccountForCustomer(
            @PathVariable Long id,
            @RequestBody @Valid AccountRequest request
    ) {
        log.info("Creating account for customer id: {}, account number: {}", id, request.getNumber());
        return ResponseEntity.ok(customerFacade.createAccountForCustomer(id, request));
    }

    @DeleteMapping("/{id}/accounts/{accountId}")
    public ResponseEntity<Void> deleteAccountFromCustomer(
            @PathVariable Long id,
            @PathVariable Long accountId
    ) {
        log.info("Deleting account id: {} from customer id: {}", accountId, id);
        boolean deleted = customerFacade.deleteAccountFromCustomer(id, accountId);
        return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}

