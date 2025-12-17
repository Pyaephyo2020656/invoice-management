package com.tjd.invoicemanagement.controller;

import com.tjd.invoicemanagement.model.Invoice;
import com.tjd.invoicemanagement.service.InvoiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/invoices") 
public class InvoiceController {

    private final InvoiceService invoiceService;

    @Autowired
    public InvoiceController(InvoiceService invoiceService) {
        this.invoiceService = invoiceService;
    }

    @PostMapping
    public ResponseEntity<Invoice> createInvoice(@RequestBody Invoice invoice) {
        try {
            Invoice savedInvoice = invoiceService.createInvoice(invoice);
            return new ResponseEntity<>(savedInvoice, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            System.err.println("Invoice Validation Error: " + e.getMessage());
            return ResponseEntity.badRequest().<Invoice>build();
        } catch (Exception e) {
            System.err.println("Error creating invoice: " + e.getMessage());
            return ResponseEntity.internalServerError().<Invoice>build();
        }
    }

    @GetMapping
    public ResponseEntity<List<Invoice>> getAllInvoices() {
        List<Invoice> invoices = invoiceService.findAll(); 
        return new ResponseEntity<>(invoices, HttpStatus.OK);
    }

    @GetMapping("/{invoiceNumber}")
    public ResponseEntity<Invoice> getInvoiceByNumber(@PathVariable("invoiceNumber") String invoiceNumber) {
        return invoiceService.findById(invoiceNumber)
                .map(invoice -> new ResponseEntity<>(invoice, HttpStatus.OK))
                .orElseGet(() -> ResponseEntity.notFound().<Invoice>build());
    }

    @DeleteMapping("/{invoiceNumber}")
    public ResponseEntity<HttpStatus> deleteInvoice(@PathVariable("invoiceNumber") String invoiceNumber) {
        try {
            invoiceService.deleteById(invoiceNumber);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT); 
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}