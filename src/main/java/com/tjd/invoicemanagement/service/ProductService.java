package com.tjd.invoicemanagement.service;

import com.tjd.invoicemanagement.model.Product; 
import com.tjd.invoicemanagement.repository.ProductRepository; 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service // The Spring Bean name will be "productService"
public class ProductService { 

    // 1. Dependency Injection: Inject the ProductRepository
    private final ProductRepository productRepository;

    // Best practice: Use constructor injection (autowired is implied in modern Spring)
    @Autowired
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    /**
     * Creates or updates a product/service package.
     */
    public Product save(Product product) {
        // Business Logic Example: Ensure standard price is positive
        if (product.getStandardMonthlyPrice() == null || product.getStandardMonthlyPrice().signum() <= 0) {
            throw new IllegalArgumentException("Standard price must be positive.");
        }
        return productRepository.save(product);
    }

    /**
     * Retrieves a product/service package by ID.
     */
    public Optional<Product> findById(Integer productId) {
        return productRepository.findById(productId);
    }

    /**
     * Retrieves all product/service packages.
     */
    public List<Product> findAll() {
        return productRepository.findAll();
    }

    /**
     * Deletes a product/service package by ID.
     */
    public void deleteById(Integer productId) {
        productRepository.deleteById(productId);
    }
}