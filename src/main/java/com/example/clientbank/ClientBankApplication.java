package com.example.clientbank;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@ComponentScan(basePackages = "com.example.clientbank")
@EnableJpaAuditing
public class ClientBankApplication {

	public static void main(String[] args) {
		SpringApplication.run(ClientBankApplication.class, args);
	}
}
