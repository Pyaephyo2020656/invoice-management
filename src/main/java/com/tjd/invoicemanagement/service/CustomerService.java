package com.tjd.invoicemanagement.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tjd.invoicemanagement.model.Customer;
import com.tjd.invoicemanagement.repository.CustomerRepository;

@Service
public class CustomerService {

	// 1. Dependency Injection: Inject the CustomerRepository
	private final CustomerRepository customerRepository;

	@Autowired
	public CustomerService(CustomerRepository customerRepository) {
		this.customerRepository = customerRepository;
	}

	// --- CRUD Methods ---

	/**
	 * Creates a new customer or updates an existing one. Includes basic validation
	 * (business logic).
	 */
	public Customer save(Customer customer) {
		// Business Logic Example: Ensure a customer ID and name are present
		if (customer.getCustomerId() == null || customer.getCustomerId().isEmpty()) {
			throw new IllegalArgumentException("Customer ID cannot be empty.");
		}
		if (customer.getName() == null || customer.getName().isEmpty()) {
			throw new IllegalArgumentException("Customer name cannot be empty.");
		}

		// Before saving, you could add custom logic, like formatting phone numbers.

		return customerRepository.save(customer);
	}

	/**
	 * Retrieves a customer by their ID.
	 */
	public Optional<Customer> findById(String customerId) {
		return customerRepository.findById(customerId);
	}

	/**
	 * Retrieves all customers.
	 */
	public List<Customer> findAll() {
		return customerRepository.findAll();
	}

	/**
	 * Deletes a customer by their ID.
	 */
	public void deleteById(String customerId) {
		// Business Logic Example: Check if customer has outstanding invoices before
		// deletion
		// (For now, we just delete. We'll add this complexity later if needed.)
		customerRepository.deleteById(customerId);
	}
}