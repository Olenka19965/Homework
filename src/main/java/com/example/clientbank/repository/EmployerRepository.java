package com.example.clientbank.repository;

import com.example.clientbank.model.Employer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployerRepository extends JpaRepository<Employer, Long> {
    boolean existsByName(String name);
}
