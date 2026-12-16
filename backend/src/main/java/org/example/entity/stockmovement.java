package org.example.entity;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "stockmovement")
public class stockmovement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @ManyToOne(optional = false)
    private Product product;

    @ManyToOne(optional = false)
    private users employee;
    @Column(nullable = false)
    public String type;
    @Column(nullable = false)
    private int quantity;
    private LocalDate movementDate;
    @Column(nullable = false)
    private String status ="pending";


    public long getId() {
        return id;
    }

    public Product getProduct() {
        return product;
    }

    public users getEmployee() {
        return employee;
    }

    public int getQuantity() {
        return quantity;
    }

    public LocalDate getMovementDate() {
        return movementDate;
    }

    public void setMovementDate(LocalDate movementDate) {
        this.movementDate = movementDate;
    }

    public String getStatus() {
        return status;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public void setEmployee(users users) {
        this.employee = users;
    }

    public int getquantity() {
        return 0;
    }

    public void setStatus(String newStatus) {
        this.status = newStatus;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public Object gettype() {
        return null;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Long productId() {
        return 0L;
    }

    public Object type() {
        return null;
    }
}
