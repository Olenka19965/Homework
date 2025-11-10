package com.example.clientbank.controller;
import com.example.clientbank.dto.EmployerRequest;
import com.example.clientbank.dto.EmployerResponse;
import com.example.clientbank.facade.EmployerFacade;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/employers")
@Validated
public class EmployerController {

    private final EmployerFacade employerFacade;

    public EmployerController(EmployerFacade employerFacade) {
        this.employerFacade = employerFacade;
    }

    @GetMapping
    public ResponseEntity<List<EmployerResponse>> getAllEmployers() {
        log.info("Fetching all employers");
        List<EmployerResponse> employers = employerFacade.getAllEmployers();
        return ResponseEntity.ok(employers);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployerResponse> getEmployerById(@PathVariable Long id) {
        log.info("Fetching employer with id: {}", id);
        EmployerResponse response = employerFacade.getEmployerById(id);
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<EmployerResponse> createEmployer(@RequestBody @Valid EmployerRequest request) {
        log.info("Creating employer with name: {}", request.getName());
        EmployerResponse created = employerFacade.createEmployer(request);
        return ResponseEntity.ok(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmployerResponse> updateEmployer(
            @PathVariable Long id,
            @RequestBody @Valid EmployerRequest request
    ) {
        log.info("Updating employer with id: {}", id);
        EmployerResponse updated = employerFacade.updateEmployer(id, request);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployer(@PathVariable Long id) {
        log.info("Deleting employer with id: {}", id);
        boolean deleted = employerFacade.deleteEmployer(id);
        return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}

