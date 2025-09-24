package com.example.client_bank.service;

import com.example.client_bank.model.Employer;
import java.util.List;

public interface EmployerService {
    Employer createEmployer(String name, String address);
    Employer updateEmployer(Long id, String name, String address);
    boolean deleteEmployer(Long id);
    Employer getEmployerById(Long id);
    List<Employer> getAllEmployers();
}
