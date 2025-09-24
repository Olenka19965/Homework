package com.example.client_bank.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;


@Data
@Entity
@Table(name = "accounts")
public class Account extends AbstractEntity {
    @Column(unique = true, nullable = false)
    private String number;

    @Enumerated(EnumType.STRING)
    private Currency currency;

    private Double balance = 0.0;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Customer customer;

}