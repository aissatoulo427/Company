package com.groupeisi.company.dto;

public class ProductDto {
    private Long id;
    private String ref;
    private String name;
    private int stock;

    public ProductDto() {}

    public ProductDto(Long id, String ref, String name, int stock) {
        this.id    = id;
        this.ref   = ref;
        this.name  = name;
        this.stock = stock;
    }

    public Long getId()            { return id; }
    public void setId(Long id)     { this.id = id; }

    public String getRef()         { return ref; }
    public void setRef(String ref) { this.ref = ref; }

    public String getName()           { return name; }
    public void setName(String name)  { this.name = name; }

    public int getStock()             { return stock; }
    public void setStock(int stock)   { this.stock = stock; }
}
