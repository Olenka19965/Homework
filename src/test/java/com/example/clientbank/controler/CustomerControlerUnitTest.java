package com.example.clientbank.controler;

import com.example.clientbank.controller.CustomerController;
import com.example.clientbank.dto.AccountRequest;
import com.example.clientbank.dto.CustomerRequest;
import com.example.clientbank.dto.CustomerResponse;
import com.example.clientbank.facade.CustomerFacade;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class CustomerControlerUnitTest {

    @InjectMocks
    private CustomerController customerController;

    @Mock
    private CustomerFacade customerFacade;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void shouldGetAllCustomers() {
        Page<CustomerResponse> mockPage = new PageImpl<>(List.of(new CustomerResponse(), new CustomerResponse()));
        when(customerFacade.getAllCustomers(PageRequest.of(0, 10))).thenReturn(mockPage);

        ResponseEntity<Page<CustomerResponse>> response = customerController.getAllCustomers(0, 10);

        assertThat(response.getStatusCodeValue()).isEqualTo(200);
        assertThat(response.getBody().getContent()).hasSize(2);
    }

    @Test
    void shouldGetCustomerById() {
        Long customerId = 1L;
        CustomerResponse mockResponse = new CustomerResponse();
        when(customerFacade.getCustomerById(customerId)).thenReturn(mockResponse);

        ResponseEntity<CustomerResponse> response = customerController.getCustomerById(customerId);

        assertThat(response.getStatusCodeValue()).isEqualTo(200);
        assertThat(response.getBody()).isEqualTo(mockResponse);
    }

    @Test
    void shouldCreateCustomer() {
        CustomerRequest request = new CustomerRequest();
        CustomerResponse mockResponse = new CustomerResponse();
        when(customerFacade.createCustomer(request)).thenReturn(mockResponse);

        ResponseEntity<CustomerResponse> response = customerController.createCustomer(request);

        assertThat(response.getStatusCodeValue()).isEqualTo(200);
        assertThat(response.getBody()).isEqualTo(mockResponse);
    }

    @Test
    void shouldUpdateCustomer() {
        Long customerId = 1L;
        CustomerRequest request = new CustomerRequest();
        CustomerResponse mockResponse = new CustomerResponse();
        when(customerFacade.updateCustomer(customerId, request)).thenReturn(mockResponse);

        ResponseEntity<CustomerResponse> response = customerController.updateCustomer(customerId, request);

        assertThat(response.getStatusCodeValue()).isEqualTo(200);
        assertThat(response.getBody()).isEqualTo(mockResponse);
    }

    @Test
    void shouldDeleteCustomerSuccessfully() {
        Long customerId = 1L;
        when(customerFacade.deleteCustomer(customerId)).thenReturn(true);

        ResponseEntity<Void> response = customerController.deleteCustomer(customerId);

        assertThat(response.getStatusCodeValue()).isEqualTo(204);
        assertThat(response.getBody()).isNull();
    }

    @Test
    void shouldReturnNotFoundWhenCustomerDeleteFails() {
        Long customerId = 999L;
        when(customerFacade.deleteCustomer(customerId)).thenReturn(false);

        ResponseEntity<Void> response = customerController.deleteCustomer(customerId);

        assertThat(response.getStatusCodeValue()).isEqualTo(404);
        assertThat(response.getBody()).isNull();
    }

    @Test
    void shouldCreateAccountForCustomer() {
        Long customerId = 1L;
        AccountRequest request = new AccountRequest();
        Object mockResponse = new Object();
        when(customerFacade.createAccountForCustomer(customerId, request)).thenReturn(mockResponse);

        ResponseEntity<?> response = customerController.createAccountForCustomer(customerId, request);

        assertThat(response.getStatusCodeValue()).isEqualTo(200);
        assertThat(response.getBody()).isEqualTo(mockResponse);
    }

    @Test
    void shouldDeleteAccountFromCustomerSuccessfully() {
        Long customerId = 1L;
        Long accountId = 10L;
        when(customerFacade.deleteAccountFromCustomer(customerId, accountId)).thenReturn(true);

        ResponseEntity<Void> response = customerController.deleteAccountFromCustomer(customerId, accountId);

        assertThat(response.getStatusCodeValue()).isEqualTo(204);
        assertThat(response.getBody()).isNull();
    }

    @Test
    void shouldReturnNotFoundWhenAccountDeleteFails() {
        Long customerId = 1L;
        Long accountId = 999L;
        when(customerFacade.deleteAccountFromCustomer(customerId, accountId)).thenReturn(false);

        ResponseEntity<Void> response = customerController.deleteAccountFromCustomer(customerId, accountId);

        assertThat(response.getStatusCodeValue()).isEqualTo(404);
        assertThat(response.getBody()).isNull();
    }
}


