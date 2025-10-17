package com.example.clientbank.facade;

import com.example.clientbank.dto.AccountRequest;
import com.example.clientbank.dto.AccountResponse;
import com.example.clientbank.model.Account;
import com.example.clientbank.service.AccountService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AccountFacadeImpl implements AccountFacade {
    private final AccountService accountService;
    private final ModelMapper mapper;

    public AccountFacadeImpl(AccountService accountService, ModelMapper mapper) {
        this.accountService = accountService;
        this.mapper = mapper;
    }
    @Override
    public List<AccountResponse> getAllAccounts() {
        return accountService.getAllAccounts()
                .stream()
                .map(account -> mapper.map(account, AccountResponse.class))
                .collect(Collectors.toList());
    }
    @Override
    public AccountResponse getAccountById(Long id) {
        Account account = accountService.getAccountById(id);
        return mapper.map(account, AccountResponse.class);
    }
    @Override
    public AccountResponse createAccount(AccountRequest request) {
        Account account = mapper.map(request, Account.class);
        Account saved = accountService.saveAccount(account);
        return mapper.map(saved, AccountResponse.class);
    }
    @Override
    public AccountResponse updateAccount(Long id, AccountRequest request) {
        Account updated = accountService.updateAccount(id, request);
        return mapper.map(updated, AccountResponse.class);
    }
    @Override
    public boolean deleteAccount(Long id) {
        return accountService.deleteAccount(id);
    }
}
