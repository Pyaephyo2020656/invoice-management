package com.tjd.invoicemanagement.service;

import com.tjd.invoicemanagement.model.Payment;
import com.tjd.invoicemanagement.repository.InvoiceRepository;
import com.tjd.invoicemanagement.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final InvoiceRepository invoiceRepository;

    @Autowired // Correct injection order
    public PaymentService(PaymentRepository paymentRepository, InvoiceRepository invoiceRepository) {
        this.paymentRepository = paymentRepository;
        this.invoiceRepository = invoiceRepository;
    }

    @Transactional
    public Payment createPayment(Payment payment) {
        String invoiceNumber = payment.getInvoice().getInvoiceNumber();
        
        if (invoiceNumber == null) {
            throw new IllegalArgumentException("Payment must be linked to an Invoice Number.");
        }
        
        // CRITICAL: Fetches and attaches the Invoice to validate the FK
        payment.setInvoice(invoiceRepository.findById(invoiceNumber).orElseThrow(
            () -> new IllegalArgumentException("Invoice with number " + invoiceNumber + " not found.")
        ));

        // Logic could go here to update Invoice status (e.g., to 'PARTIAL' or 'PAID')

        return paymentRepository.save(payment);
    }

    public List<Payment> findAll() {
        return paymentRepository.findAll();
    }

    public Optional<Payment> findById(Long paymentId) {
        return paymentRepository.findById(paymentId);
    }

    @Transactional
    public void deleteById(Long paymentId) {
        paymentRepository.deleteById(paymentId);
    }
}