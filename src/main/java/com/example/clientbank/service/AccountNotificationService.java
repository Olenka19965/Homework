package com.example.clientbank.service;

import com.example.clientbank.dto.AccountNotificationDto;
import com.example.clientbank.model.Account;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
public class AccountNotificationService {

    private final SimpMessagingTemplate messagingTemplate;

    public AccountNotificationService(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    public void notifyAccountChange(Account account, String action) {
        AccountNotificationDto dto = new AccountNotificationDto(
                account.getId(),
                account.getNumber(),
                account.getBalance(),
                "Account " + action + ": balance updated"
        );
        messagingTemplate.convertAndSend("/topic/account", dto);
    }
}

