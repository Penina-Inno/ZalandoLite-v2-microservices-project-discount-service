package org.example.discount_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Spring Boot application class.
 * WHY:
 * - Acts as the entry point for the Discount Service.
 * - The @SpringBootApplication annotation triggers component scanning,
 *   auto-configuration, and allows us to run the service directly.
 */
@SpringBootApplication
public class DiscountServiceApplication {
	public static void main(String[] args) {
		SpringApplication.run(DiscountServiceApplication.class, args);
	}
}

