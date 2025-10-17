package com.example.clientbank.dto;

import lombok.Data;
import jakarta.validation.constraints.*;

@Data
public class CustomerRequest {
    @NotBlank
    @Size(min = 2, message = "Name must have at least 2 characters")
    private String name;

    @NotBlank
    @Email(message = "Email must be valid")
    private String email;

    @NotNull
    @Min(value = 18, message = "Age must be at least 18")
    private Integer age;

    @NotBlank
    @Size(min = 8, message = "Password must be at least 8 characters")
    private String password;

    @NotBlank
    @Pattern(regexp = "^\\+?\\d{7,15}$", message = "Phone must be valid (7-15 digits, optional +)")
    private String phone;
}
