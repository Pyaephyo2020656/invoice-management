package com.tjd.invoicemanagement.repository;

import com.tjd.invoicemanagement.model.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InvoiceRepository extends JpaRepository<Invoice, String> {

    /**
     * FIX: Uses FETCH JOIN to load related Customer and Line Items in one query, 
     * resolving the Lazy Loading / 500 Internal Server Error when fetching all invoices.
     */
    @Query("SELECT i FROM Invoice i JOIN FETCH i.customer c LEFT JOIN FETCH i.lineItems li")
    List<Invoice> findAllWithDetails();
}