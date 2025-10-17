package com.example.clientbank.facade;

import com.example.clientbank.dto.EmployerRequest;
import com.example.clientbank.dto.EmployerResponse;
import com.example.clientbank.model.Employer;
import com.example.clientbank.service.EmployerService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployerFacadeImpl implements EmployerFacade {
    private final EmployerService employerService;
    private final ModelMapper mapper;

    public EmployerFacadeImpl(EmployerService employerService, ModelMapper mapper) {
        this.employerService = employerService;
        this.mapper = mapper;
    }
    @Override
    public List<EmployerResponse> getAllEmployers() {
        return employerService.getAllEmployers()
                .stream()
                .map(emp -> mapper.map(emp, EmployerResponse.class))
                .collect(Collectors.toList());
    }
    @Override
    public EmployerResponse getEmployerById(Long id) {
        Employer employer = employerService.getEmployerById(id);
        return mapper.map(employer, EmployerResponse.class);
    }
    @Override
    public EmployerResponse createEmployer(EmployerRequest request) {
        Employer employer = mapper.map(request, Employer.class);
        Employer saved = employerService.saveEmployer(employer);
        return mapper.map(saved, EmployerResponse.class);
    }
    @Override
    public EmployerResponse updateEmployer(Long id, EmployerRequest request) {
        Employer updated = employerService.updateEmployer(id, request);
        return mapper.map(updated, EmployerResponse.class);
    }
    @Override
    public boolean deleteEmployer(Long id) {
        return employerService.deleteEmployer(id);
    }
}
