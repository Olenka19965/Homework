package com.example.clientbank.facade;

import com.example.clientbank.dto.AccountRequest;
import com.example.clientbank.dto.AccountResponse;
import java.util.List;

public interface AccountFacade {
    List<AccountResponse> getAllAccounts();
    AccountResponse getAccountById(Long id);
    AccountResponse createAccount(AccountRequest request);
    AccountResponse updateAccount(Long id, AccountRequest request);
    boolean deleteAccount(Long id);
}
