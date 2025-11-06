package com.example.clientbank.service;

import com.example.clientbank.dto.EmployerRequest;
import com.example.clientbank.model.Employer;
import com.example.clientbank.repository.EmployerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

class EmployerServiceImplTest {

    @InjectMocks
    private EmployerServiceImpl employerService;

    @Mock
    private EmployerRepository employerRepository;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void shouldGetAllEmployers() {
        when(employerRepository.findAll()).thenReturn(List.of(new Employer(), new Employer()));

        List<Employer> result = employerService.getAllEmployers();

        assertThat(result).hasSize(2);
    }

    @Test
    void shouldGetEmployerById() {
        Employer employer = new Employer();
        employer.setId(1L);
        when(employerRepository.findById(1L)).thenReturn(Optional.of(employer));

        Employer result = employerService.getEmployerById(1L);

        assertThat(result).isEqualTo(employer);
    }

    @Test
    void shouldThrowIfEmployerNotFoundById() {
        when(employerRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> employerService.getEmployerById(99L));
    }

    @Test
    void shouldSaveEmployer() {
        Employer employer = new Employer();
        when(employerRepository.save(employer)).thenReturn(employer);

        Employer result = employerService.saveEmployer(employer);

        assertThat(result).isEqualTo(employer);
    }

    @Test
    void shouldUpdateEmployer() {
        Employer existing = new Employer();
        existing.setId(1L);
        existing.setName("Old Name");
        existing.setAddress("Old Address");

        EmployerRequest request = new EmployerRequest();
        request.setName("New Name");
        request.setAddress("New Address");

        when(employerRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(employerRepository.save(existing)).thenReturn(existing);

        Employer result = employerService.updateEmployer(1L, request);

        assertThat(result.getName()).isEqualTo("New Name");
        assertThat(result.getAddress()).isEqualTo("New Address");
    }

    @Test
    void shouldThrowIfEmployerNotFoundOnUpdate() {
        EmployerRequest request = new EmployerRequest();
        request.setName("Name");
        request.setAddress("Address");

        when(employerRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> employerService.updateEmployer(99L, request));
    }

    @Test
    void shouldReturnNullOnCreateEmployer() {
        Employer result = employerService.createEmployer("Test", "Somewhere");

        assertThat(result).isNull();
    }

    @Test
    void shouldDeleteEmployerIfExists() {
        when(employerRepository.existsById(1L)).thenReturn(true);
        doNothing().when(employerRepository).deleteById(1L);

        boolean result = employerService.deleteEmployer(1L);

        assertThat(result).isTrue();
    }

    @Test
    void shouldNotDeleteEmployerIfNotExists() {
        when(employerRepository.existsById(1L)).thenReturn(false);

        boolean result = employerService.deleteEmployer(1L);

        assertThat(result).isFalse();
    }
}


