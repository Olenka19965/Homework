package com.example.clientbank.dto;

import lombok.Data;
import java.time.Instant;
import java.util.List;

@Data
public class CustomerResponse {
    private Long id;
    private String name;
    private String email;
    private Integer age;
    private String phone;
    private List<AccountResponse> accounts;
    private List<EmployerResponse> employers;
    private Instant createdDate;
    private Instant lastModifiedDate;
}
