package com.groupeisi.company.entities;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "sales")
public class Sales {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "date_sale", nullable = false)
    private LocalDate dateS;

    @Column(name = "quantity", nullable = false)
    private int quantity;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    // ===== Constructors =====
    public Sales() {}

    public Sales(LocalDate dateS, int quantity, Product product) {
        this.dateS    = dateS;
        this.quantity = quantity;
        this.product  = product;
    }

    // ===== Getters & Setters =====
    public Long getId()              { return id; }
    public void setId(Long id)       { this.id = id; }

    public LocalDate getDateS()             { return dateS; }
    public void setDateS(LocalDate dateS)   { this.dateS = dateS; }

    public int getQuantity()              { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public Product getProduct()              { return product; }
    public void setProduct(Product product)  { this.product = product; }

    @Override
    public String toString() {
        return "Sales{id=" + id + ", dateS=" + dateS + ", quantity=" + quantity + ", product=" + product + '}';
    }
}
