package com.example.clientbank.controler;

import com.example.clientbank.controller.AccountController;
import com.example.clientbank.dto.AccountRequest;
import com.example.clientbank.dto.AccountResponse;
import com.example.clientbank.facade.AccountFacade;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class AccountControlerUnitTest {

    @InjectMocks
    private AccountController accountController;

    @Mock
    private AccountFacade accountFacade;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void shouldGetAllAccounts() {
        List<AccountResponse> mockList = List.of(new AccountResponse(), new AccountResponse());
        when(accountFacade.getAllAccounts()).thenReturn(mockList);

        ResponseEntity<List<AccountResponse>> response = accountController.getAllAccounts();

        assertThat(response.getStatusCodeValue()).isEqualTo(200);
        assertThat(response.getBody()).hasSize(2);
    }

    @Test
    void shouldGetAccountById() {
        Long accountId = 1L;
        AccountResponse mockResponse = new AccountResponse();
        when(accountFacade.getAccountById(accountId)).thenReturn(mockResponse);

        ResponseEntity<AccountResponse> response = accountController.getAccountById(accountId);

        assertThat(response.getStatusCodeValue()).isEqualTo(200);
        assertThat(response.getBody()).isEqualTo(mockResponse);
    }

    @Test
    void shouldCreateAccount() {
        AccountRequest request = new AccountRequest();
        AccountResponse mockResponse = new AccountResponse();
        when(accountFacade.createAccount(request)).thenReturn(mockResponse);

        ResponseEntity<AccountResponse> response = accountController.createAccount(request);

        assertThat(response.getStatusCodeValue()).isEqualTo(200);
        assertThat(response.getBody()).isEqualTo(mockResponse);
    }

    @Test
    void shouldUpdateAccount() {
        Long accountId = 1L;
        AccountRequest request = new AccountRequest();
        AccountResponse mockResponse = new AccountResponse();
        when(accountFacade.updateAccount(accountId, request)).thenReturn(mockResponse);

        ResponseEntity<AccountResponse> response = accountController.updateAccount(accountId, request);

        assertThat(response.getStatusCodeValue()).isEqualTo(200);
        assertThat(response.getBody()).isEqualTo(mockResponse);
    }

    @Test
    void shouldDeleteAccountSuccessfully() {
        Long accountId = 1L;
        when(accountFacade.deleteAccount(accountId)).thenReturn(true);

        ResponseEntity<Void> response = accountController.deleteAccount(accountId);

        assertThat(response.getStatusCodeValue()).isEqualTo(204);
        assertThat(response.getBody()).isNull();
    }

    @Test
    void shouldReturnNotFoundWhenDeleteFails() {
        Long accountId = 999L;
        when(accountFacade.deleteAccount(accountId)).thenReturn(false);

        ResponseEntity<Void> response = accountController.deleteAccount(accountId);

        assertThat(response.getStatusCodeValue()).isEqualTo(404);
        assertThat(response.getBody()).isNull();
    }
}


