package com.example.clientbank.controler;

import com.example.clientbank.controller.EmployerController;
import com.example.clientbank.dto.EmployerRequest;
import com.example.clientbank.dto.EmployerResponse;
import com.example.clientbank.facade.EmployerFacade;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class EmployerControlerUnitTest {

    @InjectMocks
    private EmployerController employerController;

    @Mock
    private EmployerFacade employerFacade;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void shouldGetAllEmployers() {
        List<EmployerResponse> mockList = List.of(new EmployerResponse(), new EmployerResponse());
        when(employerFacade.getAllEmployers()).thenReturn(mockList);

        ResponseEntity<List<EmployerResponse>> response = employerController.getAllEmployers();

        assertThat(response.getStatusCodeValue()).isEqualTo(200);
        assertThat(response.getBody()).hasSize(2);
    }

    @Test
    void shouldGetEmployerById() {
        Long employerId = 1L;
        EmployerResponse mockResponse = new EmployerResponse();
        when(employerFacade.getEmployerById(employerId)).thenReturn(mockResponse);

        ResponseEntity<EmployerResponse> response = employerController.getEmployerById(employerId);

        assertThat(response.getStatusCodeValue()).isEqualTo(200);
        assertThat(response.getBody()).isEqualTo(mockResponse);
    }

    @Test
    void shouldCreateEmployer() {
        EmployerRequest request = new EmployerRequest();
        EmployerResponse mockResponse = new EmployerResponse();
        when(employerFacade.createEmployer(request)).thenReturn(mockResponse);

        ResponseEntity<EmployerResponse> response = employerController.createEmployer(request);

        assertThat(response.getStatusCodeValue()).isEqualTo(200);
        assertThat(response.getBody()).isEqualTo(mockResponse);
    }

    @Test
    void shouldUpdateEmployer() {
        Long employerId = 1L;
        EmployerRequest request = new EmployerRequest();
        EmployerResponse mockResponse = new EmployerResponse();
        when(employerFacade.updateEmployer(employerId, request)).thenReturn(mockResponse);

        ResponseEntity<EmployerResponse> response = employerController.updateEmployer(employerId, request);

        assertThat(response.getStatusCodeValue()).isEqualTo(200);
        assertThat(response.getBody()).isEqualTo(mockResponse);
    }

    @Test
    void shouldDeleteEmployerSuccessfully() {
        Long employerId = 1L;
        when(employerFacade.deleteEmployer(employerId)).thenReturn(true);

        ResponseEntity<Void> response = employerController.deleteEmployer(employerId);

        assertThat(response.getStatusCodeValue()).isEqualTo(204);
        assertThat(response.getBody()).isNull();
    }

    @Test
    void shouldReturnNotFoundWhenEmployerDeleteFails() {
        Long employerId = 999L;
        when(employerFacade.deleteEmployer(employerId)).thenReturn(false);

        ResponseEntity<Void> response = employerController.deleteEmployer(employerId);

        assertThat(response.getStatusCodeValue()).isEqualTo(404);
        assertThat(response.getBody()).isNull();
    }
}


