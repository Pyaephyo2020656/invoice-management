package com.tjd.invoicemanagement.service;

import com.tjd.invoicemanagement.model.Invoice;
import com.tjd.invoicemanagement.model.InvoiceLineItem;
import com.tjd.invoicemanagement.repository.InvoiceRepository;
import com.tjd.invoicemanagement.repository.CustomerRepository;
import com.tjd.invoicemanagement.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional; // <-- CRITICAL: ENSURE THIS IMPORT IS PRESENT
import java.util.Optional;

@Service
public class InvoiceService {

    private final InvoiceRepository invoiceRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;

    @Autowired
    public InvoiceService(InvoiceRepository invoiceRepository, CustomerRepository customerRepository, ProductRepository productRepository) {
        this.invoiceRepository = invoiceRepository;
        this.customerRepository = customerRepository;
        this.productRepository = productRepository;
    }

    @Transactional
    public Invoice createInvoice(Invoice invoice) {
        // ... Customer Validation and Linking ...
        String customerId = invoice.getCustomer().getCustomerId();
        if (customerId == null) {
            throw new IllegalArgumentException("Invoice must be linked to a customer ID.");
        }
        invoice.setCustomer(customerRepository.findById(customerId).orElseThrow(
            () -> new IllegalArgumentException("Customer with ID " + customerId + " not found.")
        ));

        BigDecimal totalAmount = BigDecimal.ZERO;

        // ... Line Item Linking and Total Calculation ...
        if (invoice.getLineItems() != null) {
            for (InvoiceLineItem item : invoice.getLineItems()) {
                item.setInvoice(invoice); 
                
                Integer productId = item.getProduct().getProductId();
                if (productId == null) {
                    throw new IllegalArgumentException("Product ID must be provided for line items.");
                }
                
                item.setProduct(productRepository.findById(productId).orElseThrow(
                    () -> new IllegalArgumentException("Product with ID " + productId + " not found.")
                ));
                
                if (item.getLineTotal() != null) {
                    totalAmount = totalAmount.add(item.getLineTotal());
                }
            }
        }
        
        // Final Calculations (The previously error-prone section is now correct)
        invoice.setTotalAmount(totalAmount);
        
        BigDecimal totalDiscount = Optional.ofNullable(invoice.getTotalDiscount()).orElse(BigDecimal.ZERO);
        BigDecimal netAmountDue = totalAmount.subtract(totalDiscount);
        invoice.setNetAmountDue(netAmountDue);
        
        if (invoice.getStatus() == null) {
            invoice.setStatus("ISSUED");
        }
        
        return invoiceRepository.save(invoice);
    }
    
    public List<Invoice> findAll() {
        return invoiceRepository.findAllWithDetails(); 
    }

    public Optional<Invoice> findById(String invoiceNumber) {
        return invoiceRepository.findById(invoiceNumber);
    }
    
    @Transactional
    public void deleteById(String invoiceNumber) {
        invoiceRepository.deleteById(invoiceNumber);
    }
}