package com.example.clientbank.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class AccountResponse {
    private Long id;
    private String number;
    private String currency;
    private Double balance;
    private Long customerId;
}
