package com.groupeisi.company.dto;

import java.time.LocalDate;

public class SalesDto {
    private Long id;
    private LocalDate dateS;
    private int quantity;
    private Long productId;
    private String productName;

    public SalesDto() {}

    public SalesDto(Long id, LocalDate dateS, int quantity, Long productId, String productName) {
        this.id          = id;
        this.dateS       = dateS;
        this.quantity    = quantity;
        this.productId   = productId;
        this.productName = productName;
    }

    public Long getId()                  { return id; }
    public void setId(Long id)           { this.id = id; }

    public LocalDate getDateS()              { return dateS; }
    public void setDateS(LocalDate dateS)    { this.dateS = dateS; }

    public int getQuantity()              { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public Long getProductId()               { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }

    public String getProductName()                { return productName; }
    public void setProductName(String productName){ this.productName = productName; }
}
