package com.example.clientbank.service;

import com.example.clientbank.dto.AccountNotificationDto;
import com.example.clientbank.model.Account;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.messaging.simp.SimpMessagingTemplate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AccountNotificationServiceTest {

    @Mock
    private SimpMessagingTemplate messagingTemplate;

    @InjectMocks
    private AccountNotificationService notificationService;

    @Captor
    private ArgumentCaptor<AccountNotificationDto> dtoCaptor;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    private Account mockAccount() {
        Account account = new Account();
        account.setId(1L);
        account.setNumber("ACC123");
        account.setBalance(1000.0);
        return account;
    }

    @Test
    void shouldSendDepositNotification() {
        Account account = mockAccount();
        notificationService.notifyAccountChange(account, "deposit");

        verify(messagingTemplate).convertAndSend(eq("/topic/account"), dtoCaptor.capture());
        AccountNotificationDto dto = dtoCaptor.getValue();

        assertEquals(account.getId(), dto.getId());
        assertEquals(account.getNumber(), dto.getNumber());
        assertEquals(account.getBalance(), dto.getBalance());
        assertEquals("Account deposit: balance updated", dto.getMessage());
    }

    @Test
    void shouldSendWithdrawNotification() {
        Account account = mockAccount();
        notificationService.notifyAccountChange(account, "withdraw");

        verify(messagingTemplate).convertAndSend(eq("/topic/account"), dtoCaptor.capture());
        AccountNotificationDto dto = dtoCaptor.getValue();

        assertEquals("Account withdraw: balance updated", dto.getMessage());
    }

    @Test
    void shouldSendTransferOutNotification() {
        Account account = mockAccount();
        notificationService.notifyAccountChange(account, "transfer-out");

        verify(messagingTemplate).convertAndSend(eq("/topic/account"), dtoCaptor.capture());
        AccountNotificationDto dto = dtoCaptor.getValue();

        assertEquals("Account transfer-out: balance updated", dto.getMessage());
    }

    @Test
    void shouldSendTransferInNotification() {
        Account account = mockAccount();
        notificationService.notifyAccountChange(account, "transfer-in");

        verify(messagingTemplate).convertAndSend(eq("/topic/account"), dtoCaptor.capture());
        AccountNotificationDto dto = dtoCaptor.getValue();

        assertEquals("Account transfer-in: balance updated", dto.getMessage());
    }

    @Test
    void shouldSendUpdateNotification() {
        Account account = mockAccount();
        notificationService.notifyAccountChange(account, "update");

        verify(messagingTemplate).convertAndSend(eq("/topic/account"), dtoCaptor.capture());
        AccountNotificationDto dto = dtoCaptor.getValue();

        assertEquals("Account update: balance updated", dto.getMessage());
    }
}




