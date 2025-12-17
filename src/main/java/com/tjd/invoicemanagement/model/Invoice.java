package com.tjd.invoicemanagement.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "invoices")
public class Invoice {

    @Id
    @Column(name = "invoice_number", length = 20)
    private String invoiceNumber;

    // ManyToOne (Invoice to Customer)
    @ManyToOne(fetch = FetchType.EAGER) // EAGER fetch for API readability
    @JoinColumn(name = "customer_id")
    private Customer customer;

    // OneToMany (Invoice to LineItems) - EAGER fetch to solve Lazy Loading Issue
    // LineItem side has @JsonIgnore
    @OneToMany(mappedBy = "invoice", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private Set<InvoiceLineItem> lineItems = new HashSet<>();

    // OneToMany (Invoice to Payments) - Preventative FIX: Ignore this list in JSON
    @OneToMany(mappedBy = "invoice", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore // <-- CRITICAL: Prevents Invoice -> Payment -> Invoice loop
    private Set<Payment> payments = new HashSet<>();

    @Column(name = "invoice_date")
    private LocalDate invoiceDate;
    
    @Column(name = "install_date")
    private LocalDate installDate;

    @Column(length = 50)
    private String dnsn;

    @Column(name = "package_type", length = 100)
    private String packageType;

    // CRITICAL: Ensure correct field name `totalAmount`
    @Column(name = "total_amount", precision = 10, scale = 2)
    private BigDecimal totalAmount;

    @Column(name = "total_discount", precision = 10, scale = 2)
    private BigDecimal totalDiscount;

    // CRITICAL: Ensure correct field name `netAmountDue`
    @Column(name = "net_amount_due", precision = 10, scale = 2)
    private BigDecimal netAmountDue;

    @Column(length = 20)
    private String status;
    
    // --- Constructors ---
    public Invoice() {}

    // --- Getters and Setters (All methods must be present and match case exactly) ---
    
    // Primary Key
    public String getInvoiceNumber() { return invoiceNumber; }
    public void setInvoiceNumber(String invoiceNumber) { this.invoiceNumber = invoiceNumber; }

    // Relationships
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }

    public Set<InvoiceLineItem> getLineItems() { return lineItems; }
    public void setLineItems(Set<InvoiceLineItem> lineItems) { this.lineItems = lineItems; }

    public Set<Payment> getPayments() { return payments; }
    public void setPayments(Set<Payment> payments) { this.payments = payments; }

    // Dates and General Fields
    public LocalDate getInvoiceDate() { return invoiceDate; }
    public void setInvoiceDate(LocalDate invoiceDate) { this.invoiceDate = invoiceDate; }

    public LocalDate getInstallDate() { return installDate; }
    public void setInstallDate(LocalDate installDate) { this.installDate = installDate; }

    public String getDnsn() { return dnsn; }
    public void setDnsn(String dnsn) { this.dnsn = dnsn; }

    public String getPackageType() { return packageType; }
    public void setPackageType(String packageType) { this.packageType = packageType; }

    // Money Fields (The one with the error)
    public BigDecimal getTotalAmount() { return totalAmount; }
    // CRITICAL FIX: The setter must be setTotalAmount()
    public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }

    public BigDecimal getTotalDiscount() { return totalDiscount; }
    public void setTotalDiscount(BigDecimal totalDiscount) { this.totalDiscount = totalDiscount; }

    public BigDecimal getNetAmountDue() { return netAmountDue; }
    // CRITICAL FIX: The setter must be setNetAmountDue()
    public void setNetAmountDue(BigDecimal netAmountDue) { this.netAmountDue = netAmountDue; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}