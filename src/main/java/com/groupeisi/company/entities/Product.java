package com.groupeisi.company.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ref", nullable = false, unique = true, length = 50)
    private String ref;

    @Column(name = "name", nullable = false, length = 150)
    private String name;

    @Column(name = "stock", nullable = false)
    private int stock;

    // ===== Constructors =====
    public Product() {}

    public Product(String ref, String name, int stock) {
        this.ref   = ref;
        this.name  = name;
        this.stock = stock;
    }

    // ===== Getters & Setters =====
    public Long getId()            { return id; }
    public void setId(Long id)     { this.id = id; }

    public String getRef()         { return ref; }
    public void setRef(String ref) { this.ref = ref; }

    public String getName()           { return name; }
    public void setName(String name)  { this.name = name; }

    public int getStock()             { return stock; }
    public void setStock(int stock)   { this.stock = stock; }

    @Override
    public String toString() {
        return "Product{id=" + id + ", ref='" + ref + "', name='" + name + "', stock=" + stock + '}';
    }
}
