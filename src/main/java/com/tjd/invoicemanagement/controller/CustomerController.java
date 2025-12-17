package com.tjd.invoicemanagement.controller;

import com.tjd.invoicemanagement.model.Customer;
import com.tjd.invoicemanagement.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers") 
public class CustomerController {

    private final CustomerService customerService;

    @Autowired
    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    /**
     * Endpoint to create a new Customer. (POST /api/customers)
     */
    @PostMapping
    public ResponseEntity<Customer> createCustomer(@RequestBody Customer customer) {
        try {
            Customer savedCustomer = customerService.save(customer);
            return new ResponseEntity<Customer>(savedCustomer, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            // FIX: Use static factory method for 400 Bad Request
            return ResponseEntity.badRequest().build(); 
        }
    }

    /**
     * Endpoint to retrieve all Customers. (GET /api/customers)
     */
    @GetMapping
    public ResponseEntity<List<Customer>> getAllCustomers() {
        List<Customer> customers = customerService.findAll();
        return new ResponseEntity<>(customers, HttpStatus.OK);
    }

    /**
     * Endpoint to retrieve a Customer by ID. (GET /api/customers/{id})
     */
    @GetMapping("/{id}")
    public ResponseEntity<Customer> getCustomerById(@PathVariable("id") String id) {
        return customerService.findById(id)
                .map(customer -> new ResponseEntity<Customer>(customer, HttpStatus.OK))
                // FIX: Use static factory method for 404 Not Found
                .orElseGet(() -> ResponseEntity.notFound().build()); 
    }

    /**
     * Endpoint to update an existing Customer. (PUT /api/customers/{id})
     */
    @PutMapping("/{id}")
    public ResponseEntity<Customer> updateCustomer(@PathVariable("id") String id, @RequestBody Customer customerDetails) {
        return customerService.findById(id).map(existingCustomer -> {
            // This lambda must return ResponseEntity<Customer>
            customerDetails.setCustomerId(id); 
            
            try {
                Customer updatedCustomer = customerService.save(customerDetails);
                return new ResponseEntity<Customer>(updatedCustomer, HttpStatus.OK);
            } catch (IllegalArgumentException e) {
                // FIX 1: Use the static method, which returns ResponseEntity. It still needs to 
                // be considered compatible with the final return type.
                return ResponseEntity.badRequest().<Customer>build(); // Explicitly set generic type here
            }
        }).orElseGet(() -> {
            // FIX 2: Explicitly set the generic type for the notFound() method as well.
            return ResponseEntity.notFound().<Customer>build();
        }); 
    }
    /**
     * Endpoint to delete a Customer by ID. (DELETE /api/customers/{id})
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> deleteCustomer(@PathVariable("id") String id) {
        try {
            customerService.deleteById(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT); 
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}