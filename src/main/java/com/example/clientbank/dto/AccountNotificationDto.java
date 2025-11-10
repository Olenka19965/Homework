package com.example.clientbank.dto;

public class AccountNotificationDto {
    private Long id;
    private String number;
    private Double balance;
    private String message;

    public AccountNotificationDto(Long id, String number, Double balance, String message) {
        this.id = id;
        this.number = number;
        this.balance = balance;
        this.message = message;
    }

    public Long getId() { return id; }
    public String getNumber() { return number; }
    public Double getBalance() { return balance; }
    public String getMessage() { return message; }

    public void setId(Long id) { this.id = id; }
    public void setNumber(String number) { this.number = number; }
    public void setBalance(Double balance) { this.balance = balance; }
    public void setMessage(String message) { this.message = message; }
}


