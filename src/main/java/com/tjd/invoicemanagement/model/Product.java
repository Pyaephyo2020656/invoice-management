package com.tjd.invoicemanagement.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "products_services")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product { // <--- RENAMED from ProductService

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "product_id")
    private Integer productId;

    @Column(name = "name", length = 100, nullable = false)
    private String name;

    @Column(name = "service_type", length = 50, nullable = false)
    private String serviceType;

    @Column(name = "bandwidth_mbps")
    private Integer bandwidthMbps;

    @Column(name = "standard_monthly_price", precision = 10, scale = 2, nullable = false)
    private BigDecimal standardMonthlyPrice;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;
}