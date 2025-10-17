package com.example.clientbank.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class EmployerRequest {
    @NotBlank
    @Size(min = 3, message = "Company name must have at least 3 characters")
    private String name;

    @NotBlank
    @Size(min = 3, message = "Address must have at least 3 characters")
    private String address;
}
