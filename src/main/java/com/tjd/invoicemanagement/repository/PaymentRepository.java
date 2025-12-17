package com.tjd.invoicemanagement.repository;

import com.tjd.invoicemanagement.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {
    // Payment ID is typically Long or Integer (using Long here based on standard practice)
}