package com.tjd.invoicemanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tjd.invoicemanagement.model.Customer;

public interface CustomerRepository extends JpaRepository<Customer, String> {
    // Standard CRUD methods are inherited.
    // We specify the Entity (Customer) and its PK type (String).
}