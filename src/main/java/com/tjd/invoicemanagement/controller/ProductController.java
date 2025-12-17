package com.tjd.invoicemanagement.controller;

import com.tjd.invoicemanagement.model.Product;
import com.tjd.invoicemanagement.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products") 
public class ProductController {

    private final ProductService productService;

    @Autowired
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    /**
     * Endpoint to create a new Product. (POST /api/products)
     */
    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody Product product) {
        try {
            Product savedProduct = productService.save(product);
            return new ResponseEntity<Product>(savedProduct, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            // FIX: Use static factory method for 400 Bad Request
            return ResponseEntity.badRequest().build(); 
        }
    }

    /**
     * Endpoint to retrieve all Products. (GET /api/products)
     */
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        List<Product> products = productService.findAll();
        return new ResponseEntity<>(products, HttpStatus.OK);
    }

    /**
     * Endpoint to retrieve a Product by ID. (GET /api/products/{id})
     */
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable("id") Integer id) {
        return productService.findById(id)
                .map(product -> new ResponseEntity<Product>(product, HttpStatus.OK))
                // FIX: Use static factory method for 404 Not Found
                .orElseGet(() -> ResponseEntity.notFound().build()); 
    }

    /**
     * Endpoint to update an existing Product. (PUT /api/products/{id})
     */
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable("id") Integer id, @RequestBody Product productDetails) {
        // The entire chain must resolve to ResponseEntity<Product>
        return productService.findById(id).map(existingProduct -> {
            
            productDetails.setProductId(id); 
            
            try {
                Product updatedProduct = productService.save(productDetails);
                
                // PATH 1: Successful Update (Returns a body)
                return new ResponseEntity<Product>(updatedProduct, HttpStatus.OK);
                
            } catch (IllegalArgumentException e) {
                // PATH 2: Invalid Data (Returns null body with 400)
                // FINAL FIX: Use the static builder and explicitly set the type.
                return ResponseEntity.badRequest().<Product>build(); 
            }
        // PATH 3: Product Not Found (Returns null body with 404)
        // FINAL FIX: Use the static builder and explicitly set the type for the orElseGet() path.
        }).orElseGet(() -> ResponseEntity.notFound().<Product>build());
    }
 
     
    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> deleteProduct(@PathVariable("id") Integer id) {
        try {
            productService.deleteById(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT); 
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}