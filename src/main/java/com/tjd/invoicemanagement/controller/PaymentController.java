package com.tjd.invoicemanagement.controller;

import com.tjd.invoicemanagement.model.Payment;
import com.tjd.invoicemanagement.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payments") 
public class PaymentController {

    private final PaymentService paymentService;

    @Autowired
    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    /**
     * Endpoint to create a new Payment. (POST /api/payments)
     */
    @PostMapping
    public ResponseEntity<Payment> createPayment(@RequestBody Payment payment) {
        try {
            Payment savedPayment = paymentService.createPayment(payment);

            // Returns 201 Created status
            return new ResponseEntity<>(savedPayment, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            System.err.println("Payment Validation Error: " + e.getMessage());
            return ResponseEntity.badRequest().<Payment>build();
        } catch (Exception e) {
            System.err.println("Error creating payment: " + e.getMessage());
            return ResponseEntity.internalServerError().<Payment>build();
        }
    }

    /**
     * Endpoint to retrieve all Payments. (GET /api/payments)
     */
    @GetMapping
    public ResponseEntity<List<Payment>> getAllPayments() {
        List<Payment> payments = paymentService.findAll();
        return new ResponseEntity<>(payments, HttpStatus.OK);
    }

    /**
     * Endpoint to retrieve a single Payment by its ID. (GET /api/payments/{id})
     */
    @GetMapping("/{id}")
    public ResponseEntity<Payment> getPaymentById(@PathVariable("id") Long id) {
        return paymentService.findById(id)
                .map(payment -> new ResponseEntity<>(payment, HttpStatus.OK))
                .orElseGet(() -> ResponseEntity.notFound().<Payment>build());
    }
    
    // DELETE method for completeness
    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> deletePayment(@PathVariable("id") Long id) {
        try {
            paymentService.deleteById(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT); 
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}