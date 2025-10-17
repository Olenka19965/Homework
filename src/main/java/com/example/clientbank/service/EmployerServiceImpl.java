package com.example.clientbank.service;

import com.example.clientbank.dto.EmployerRequest;
import com.example.clientbank.model.Employer;
import com.example.clientbank.repository.EmployerRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EmployerServiceImpl implements EmployerService {
    private final EmployerRepository employerRepository;
    public EmployerServiceImpl(EmployerRepository employerRepository) {
        this.employerRepository = employerRepository;
    }
    @Override
    public List<Employer> getAllEmployers() {
        return employerRepository.findAll();
    }
    @Override
    public Employer getEmployerById(Long id) {
        return employerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employer not found with id: " + id));
    }
    @Override
    public Employer saveEmployer(Employer employer) {
        return employerRepository.save(employer);
    }
    @Override
    public Employer updateEmployer(Long id, EmployerRequest request) {
        Employer existing = getEmployerById(id);
        existing.setName(request.getName());
        existing.setAddress(request.getAddress());
        return employerRepository.save(existing);
    }
    @Override
    public Employer createEmployer(String name, String address) {
        return null;
    }
    @Override
    public boolean deleteEmployer(Long id) {
        if (employerRepository.existsById(id)) {
            employerRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
