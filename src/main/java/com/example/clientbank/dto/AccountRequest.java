package com.example.clientbank.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AccountRequest {
    @NotBlank
    private String number;

    @NotNull
    private String currency;
    private Double balance;

    @NotNull
    private Long customerId;
}
