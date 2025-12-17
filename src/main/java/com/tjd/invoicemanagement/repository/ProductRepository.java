package com.tjd.invoicemanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tjd.invoicemanagement.model.Product;

public interface ProductRepository extends JpaRepository<Product, Integer> {
    // Standard CRUD methods are inherited.
    // Entity: ProductService, PK Type: Integer.
}