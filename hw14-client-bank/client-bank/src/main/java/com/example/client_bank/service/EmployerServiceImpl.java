package com.example.client_bank.service;

import com.example.client_bank.model.Employer;
import com.example.client_bank.repository.EmployerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class EmployerServiceImpl implements EmployerService {

    private final EmployerRepository employerRepository;

    public EmployerServiceImpl(EmployerRepository employerRepository) {
        this.employerRepository = employerRepository;
    }

    @Override
    public Employer createEmployer(String name, String address) {
        Employer employer = new Employer();
        employer.setName(name);
        employer.setAddress(address);
        return employerRepository.save(employer);
    }

    @Override
    public Employer updateEmployer(Long id, String name, String address) {
        Employer existing = employerRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Employer not found with id " + id));
        existing.setName(name);
        existing.setAddress(address);
        return employerRepository.save(existing);
    }

    @Override
    public boolean deleteEmployer(Long id) {
        if (!employerRepository.existsById(id)) return false;
        employerRepository.deleteById(id);
        return true;
    }

    @Override
    public Employer getEmployerById(Long id) {
        return employerRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Employer not found with id " + id));
    }

    @Override
    public List<Employer> getAllEmployers() {
        return employerRepository.findAll();
    }
}
