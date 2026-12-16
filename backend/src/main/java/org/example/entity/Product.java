package org.example.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Email;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(nullable = false)
    private String name;
    @Column(name = "categoly", nullable = false)
    private String category;
    @NotBlank(message = "Supplier is required")
    @Column(nullable = false)
    private String supplier;
    @Email(message = "Supplier email must be valid")
    @Column(name = "supplier_email")
    private String supplierEmail;
    @Column(nullable = false)
    private Integer quantity;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime created_at;
    @Column(name = "unit_price", nullable = false)
    private BigDecimal unitPrice;
    @Column(name = "reorder_level", nullable = false)
    private Integer reorderLevel;





    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public String getCategory() {
        return category;
    }

    public String getSupplier() {
        return supplier;
    }

    public String getSupplierEmail() {
        return supplierEmail;
    }

    public LocalDateTime getCreated_at() {
        return created_at;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public Integer getReorderLevel() {
        return reorderLevel;
    }

    public void setCreated_at(LocalDateTime created_at) {
        this.created_at = created_at;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setSupplier(String supplier) {
        this.supplier = supplier;
    }

    public void setSupplierEmail(String supplierEmail) {
        this.supplierEmail = supplierEmail;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public void setReorderLevel(Integer reorderLevel) {
        this.reorderLevel = reorderLevel;
    }

    public void setId(Long id) { this.id = id; }
}

