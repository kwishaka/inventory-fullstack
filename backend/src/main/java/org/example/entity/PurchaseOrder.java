package org.example.entity;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "purchaseorder")
public class PurchaseOrder {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional = false)
    private Product product;
    @Column(nullable = false)
    private Integer quantity;
    @Column(nullable = false)
    private String Platform;
    @Column(nullable = false)
    private String externalorderNumber;
    @Column(nullable = false)
    private String status = "Ordered";

    private LocalDate orderDate;
    private LocalDate received;

    public Long getId() {
        return id;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public String getPlatform() {
        return Platform;
    }

    public void setPlatform(String platform) {
        this.Platform = platform;
    }

    public String getExternalorderNumber() {
        return externalorderNumber;
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public LocalDate getReceived() {
        return received;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setExternalOrderNumber(String externalOrderNumber) {
        this.externalorderNumber = externalOrderNumber;
    }

    public void setOrderDate(LocalDate orderDate) {
        this.orderDate = orderDate;
    }

    public void setReceivedDate(LocalDate received) {
        this.received = received;
    }

}
