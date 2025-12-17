package com.tjd.invoicemanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tjd.invoicemanagement.model.InvoiceLineItem;

public interface InvoiceLineItemRepository extends JpaRepository<InvoiceLineItem, Integer> {
    // Standard CRUD methods are inherited.
    // Entity: InvoiceLineItem, PK Type: Integer.
}
