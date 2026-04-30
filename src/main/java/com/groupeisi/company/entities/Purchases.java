package com.groupeisi.company.entities;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "purchases")
public class Purchases {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "date_purchase", nullable = false)
    private LocalDate dateP;

    @Column(name = "quantity", nullable = false)
    private int quantity;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    // ===== Constructors =====
    public Purchases() {}

    public Purchases(LocalDate dateP, int quantity, Product product) {
        this.dateP    = dateP;
        this.quantity = quantity;
        this.product  = product;
    }

    // ===== Getters & Setters =====
    public Long getId()              { return id; }
    public void setId(Long id)       { this.id = id; }

    public LocalDate getDateP()             { return dateP; }
    public void setDateP(LocalDate dateP)   { this.dateP = dateP; }

    public int getQuantity()             { return quantity; }
    public void setQuantity(int quantity){ this.quantity = quantity; }

    public Product getProduct()              { return product; }
    public void setProduct(Product product)  { this.product = product; }

    @Override
    public String toString() {
        return "Purchases{id=" + id + ", dateP=" + dateP + ", quantity=" + quantity + ", product=" + product + '}';
    }
}
