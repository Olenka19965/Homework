package com.example.clientbank.facade;

import com.example.clientbank.dto.EmployerRequest;
import com.example.clientbank.dto.EmployerResponse;

import java.util.List;

public interface EmployerFacade {
    List<EmployerResponse> getAllEmployers();
    EmployerResponse getEmployerById(Long id);
    EmployerResponse createEmployer(EmployerRequest request);
    EmployerResponse updateEmployer(Long id, EmployerRequest request);
    boolean deleteEmployer(Long id);
}
