package com.example.client_bank.model;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@Table(name = "employers")
public class Employer extends AbstractEntity {

    private String name;
    private String address;

    @ManyToMany(mappedBy = "employers")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private List<Customer> customers = new ArrayList<>();
}
