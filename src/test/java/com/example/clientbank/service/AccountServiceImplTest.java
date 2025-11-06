package com.example.clientbank.service;

import com.example.clientbank.dto.AccountRequest;
import com.example.clientbank.model.Account;
import com.example.clientbank.repository.AccountRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

class AccountServiceImplTest {

    @InjectMocks
    private AccountServiceImpl accountService;

    @Mock
    private AccountRepository accountRepository;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void shouldGetAllAccounts() {
        when(accountRepository.findAll()).thenReturn(List.of(new Account(), new Account()));

        List<Account> result = accountService.getAllAccounts();

        assertThat(result).hasSize(2);
    }

    @Test
    void shouldGetAccountById() {
        Account account = new Account();
        account.setId(1L);
        when(accountRepository.findById(1L)).thenReturn(Optional.of(account));

        Account result = accountService.getAccountById(1L);

        assertThat(result).isEqualTo(account);
    }

    @Test
    void shouldThrowIfAccountByIdNotFound() {
        when(accountRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> accountService.getAccountById(99L));
    }

    @Test
    void shouldGetAccountByNumber() {
        Account account = new Account();
        account.setNumber("ABC123");
        when(accountRepository.findByNumber("ABC123")).thenReturn(Optional.of(account));

        Account result = accountService.getAccountByNumber("ABC123");

        assertThat(result).isEqualTo(account);
    }

    @Test
    void shouldThrowIfAccountByNumberNotFound() {
        when(accountRepository.findByNumber("XYZ")).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> accountService.getAccountByNumber("XYZ"));
    }

    @Test
    void shouldSaveAccount() {
        Account account = new Account();
        when(accountRepository.save(account)).thenReturn(account);

        Account result = accountService.saveAccount(account);

        assertThat(result).isEqualTo(account);
    }

    @Test
    void shouldUpdateAccount() {
        Account existing = new Account();
        existing.setId(1L);
        existing.setNumber("OLD");
        existing.setBalance(100.0);

        AccountRequest request = new AccountRequest();
        request.setNumber("NEW");
        request.setBalance(200.0);

        when(accountRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(accountRepository.save(any())).thenReturn(existing);

        Account result = accountService.updateAccount(1L, request);

        assertThat(result.getNumber()).isEqualTo("NEW");
        assertThat(result.getBalance()).isEqualTo(200.0);
    }

    @Test
    void shouldDeleteAccountIfExists() {
        when(accountRepository.existsById(1L)).thenReturn(true);
        doNothing().when(accountRepository).deleteById(1L);

        boolean result = accountService.deleteAccount(1L);

        assertThat(result).isTrue();
    }

    @Test
    void shouldNotDeleteAccountIfNotExists() {
        when(accountRepository.existsById(1L)).thenReturn(false);

        boolean result = accountService.deleteAccount(1L);

        assertThat(result).isFalse();
    }

    @Test
    void shouldDepositToAccount() {
        Account account = new Account();
        account.setNumber("ABC");
        account.setBalance(100.0);

        when(accountRepository.findByNumber("ABC")).thenReturn(Optional.of(account));
        when(accountRepository.save(any())).thenReturn(account);

        Account result = accountService.deposit("ABC", 50.0);

        assertThat(result.getBalance()).isEqualTo(150.0);
    }

    @Test
    void shouldThrowIfDepositNegative() {
        when(accountRepository.findByNumber("ABC")).thenReturn(Optional.of(new Account()));

        assertThrows(IllegalArgumentException.class, () -> accountService.deposit("ABC", -10.0));
    }

    @Test
    void shouldWithdrawFromAccount() {
        Account account = new Account();
        account.setNumber("ABC");
        account.setBalance(100.0);

        when(accountRepository.findByNumber("ABC")).thenReturn(Optional.of(account));
        when(accountRepository.save(any())).thenReturn(account);

        Account result = accountService.withdraw("ABC", 40.0);

        assertThat(result.getBalance()).isEqualTo(60.0);
    }

    @Test
    void shouldThrowIfWithdrawNegative() {
        when(accountRepository.findByNumber("ABC")).thenReturn(Optional.of(new Account()));

        assertThrows(IllegalArgumentException.class, () -> accountService.withdraw("ABC", -10.0));
    }

    @Test
    void shouldThrowIfWithdrawTooMuch() {
        Account account = new Account();
        account.setBalance(30.0);
        when(accountRepository.findByNumber("ABC")).thenReturn(Optional.of(account));

        assertThrows(IllegalArgumentException.class, () -> accountService.withdraw("ABC", 50.0));
    }

    @Test
    void shouldTransferBetweenAccounts() {
        Account from = new Account();
        from.setNumber("FROM");
        from.setBalance(100.0);

        Account to = new Account();
        to.setNumber("TO");
        to.setBalance(50.0);

        when(accountRepository.findByNumber("FROM")).thenReturn(Optional.of(from));
        when(accountRepository.findByNumber("TO")).thenReturn(Optional.of(to));

        accountService.transfer("FROM", "TO", 40.0);

        verify(accountRepository).save(from);
        verify(accountRepository).save(to);
        assertThat(from.getBalance()).isEqualTo(60.0);
        assertThat(to.getBalance()).isEqualTo(90.0);
    }

    @Test
    void shouldThrowIfTransferAmountNegative() {
        assertThrows(IllegalArgumentException.class, () -> accountService.transfer("FROM", "TO", -10.0));
    }

    @Test
    void shouldThrowIfTransferInsufficientFunds() {
        Account from = new Account();
        from.setBalance(20.0);
        Account to = new Account();
        to.setBalance(50.0);

        when(accountRepository.findByNumber("FROM")).thenReturn(Optional.of(from));
        when(accountRepository.findByNumber("TO")).thenReturn(Optional.of(to));

        assertThrows(IllegalArgumentException.class, () -> accountService.transfer("FROM", "TO", 30.0));
    }
}

