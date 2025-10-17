package com.example.clientbank;

import com.example.clientbank.model.Customer;
import com.example.clientbank.repository.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class DataCheckRunner implements CommandLineRunner {
    private final CustomerRepository customerRepository;
    public DataCheckRunner(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }
    @Override
    @Transactional
    public void run(String... args) throws Exception {
        System.out.println("=== Checking cascade delete ===");
        Customer customer = customerRepository.findById(1L).orElse(null);
        if (customer != null) {
            System.out.println("Customer: " + customer.getName());
            System.out.println("Number of accounts: " + customer.getAccounts().size());
            System.out.println("Deleting customer...");
            customerRepository.delete(customer);
            customerRepository.flush();
            System.out.println("Customer deleted successfully!");
        } else {
            System.out.println("Customer with ID 1 not found.");
        }
    }
}