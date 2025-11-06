package com.example.clientbank.service;

import com.example.clientbank.model.Account;
import com.example.clientbank.model.Customer;
import com.example.clientbank.repository.AccountRepository;
import com.example.clientbank.repository.CustomerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

class CustomerServiceImplTest {

    @InjectMocks
    private CustomerServiceImpl customerService;

    @Mock
    private CustomerRepository customerRepository;

    @Mock
    private AccountRepository accountRepository;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void shouldSaveCustomer() {
        Customer customer = new Customer();
        when(customerRepository.save(customer)).thenReturn(customer);

        Customer result = customerService.saveCustomer(customer);

        assertThat(result).isEqualTo(customer);
    }

    @Test
    void shouldUpdateCustomer() {
        Customer existing = new Customer();
        existing.setId(1L);
        Customer update = new Customer();
        update.setName("Olena");
        update.setEmail("olena@example.com");
        update.setAge(30);
        update.setPhone("123456789");
        update.setPassword("secure");

        when(customerRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(customerRepository.save(any())).thenReturn(existing);

        Customer result = customerService.updateCustomer(1L, update);

        assertThat(result.getName()).isEqualTo("Olena");
        assertThat(result.getEmail()).isEqualTo("olena@example.com");
    }

    @Test
    void shouldThrowIfCustomerNotFoundOnUpdate() {
        when(customerRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(NoSuchElementException.class, () -> customerService.updateCustomer(99L, new Customer()));
    }

    @Test
    void shouldDeleteCustomerIfExists() {
        when(customerRepository.existsById(1L)).thenReturn(true);
        doNothing().when(customerRepository).deleteById(1L);

        boolean result = customerService.deleteCustomer(1L);

        assertThat(result).isTrue();
    }

    @Test
    void shouldNotDeleteCustomerIfNotExists() {
        when(customerRepository.existsById(1L)).thenReturn(false);

        boolean result = customerService.deleteCustomer(1L);

        assertThat(result).isFalse();
    }

    @Test
    void shouldGetCustomerById() {
        Customer customer = new Customer();
        when(customerRepository.findById(1L)).thenReturn(Optional.of(customer));

        Customer result = customerService.getCustomerById(1L);

        assertThat(result).isEqualTo(customer);
    }

    @Test
    void shouldThrowIfCustomerNotFoundById() {
        when(customerRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(NoSuchElementException.class, () -> customerService.getCustomerById(99L));
    }

    @Test
    void shouldGetAllCustomers() {
        Page<Customer> page = new PageImpl<>(List.of(new Customer(), new Customer()));
        when(customerRepository.findAll(any(PageRequest.class))).thenReturn(page);

        Page<Customer> result = customerService.getAllCustomers(PageRequest.of(0, 10));

        assertThat(result.getContent()).hasSize(2);
    }

    @Test
    void shouldCreateAccountForCustomer() {
        Customer customer = new Customer();
        customer.setAccounts(new ArrayList<>());
        Account account = new Account();

        when(customerRepository.findById(1L)).thenReturn(Optional.of(customer));
        when(accountRepository.save(account)).thenReturn(account);
        when(customerRepository.save(customer)).thenReturn(customer);

        Account result = customerService.createAccountForCustomer(1L, account);

        assertThat(result).isEqualTo(account);
        assertThat(customer.getAccounts()).contains(account);
    }

    @Test
    void shouldThrowIfCustomerNotFoundOnAccountCreate() {
        when(customerRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(NoSuchElementException.class, () -> customerService.createAccountForCustomer(99L, new Account()));
    }

    @Test
    void shouldDeleteAccountFromCustomer() {
        Customer customer = new Customer();
        Account account = new Account();
        account.setId(10L);
        List<Account> accounts = new ArrayList<>();
        accounts.add(account);
        customer.setAccounts(accounts);

        when(customerRepository.findById(1L)).thenReturn(Optional.of(customer));
        when(accountRepository.findById(10L)).thenReturn(Optional.of(account));
        doNothing().when(accountRepository).delete(account);
        when(customerRepository.save(customer)).thenReturn(customer);

        boolean result = customerService.deleteAccountFromCustomer(1L, 10L);

        assertThat(result).isTrue();
        assertThat(customer.getAccounts()).doesNotContain(account);
    }

    @Test
    void shouldThrowIfCustomerNotFoundOnAccountDelete() {
        when(customerRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(NoSuchElementException.class, () -> customerService.deleteAccountFromCustomer(99L, 10L));
    }

    @Test
    void shouldThrowIfAccountNotFoundOnAccountDelete() {
        Customer customer = new Customer();
        when(customerRepository.findById(1L)).thenReturn(Optional.of(customer));
        when(accountRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(NoSuchElementException.class, () -> customerService.deleteAccountFromCustomer(1L, 999L));
    }

    @Test
    void shouldThrowIfAccountNotLinkedToCustomer() {
        Customer customer = new Customer();
        customer.setAccounts(new ArrayList<>());
        Account account = new Account();
        account.setId(10L);

        when(customerRepository.findById(1L)).thenReturn(Optional.of(customer));
        when(accountRepository.findById(10L)).thenReturn(Optional.of(account));

        assertThrows(NoSuchElementException.class, () -> customerService.deleteAccountFromCustomer(1L, 10L));
    }
}


