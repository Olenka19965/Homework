package com.example.clientbank.service;

import com.example.clientbank.dto.EmployerRequest;
import com.example.clientbank.model.Employer;
import java.util.List;

public interface EmployerService {
    List<Employer> getAllEmployers();
    Employer getEmployerById(Long id);
    Employer saveEmployer(Employer employer);
    Employer updateEmployer(Long id, EmployerRequest request);
    Employer createEmployer(String name, String address);
    boolean deleteEmployer(Long id);
}
