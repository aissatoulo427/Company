package com.groupeisi.company.dto;

import java.time.LocalDate;

public class PurchasesDto {
    private Long id;
    private LocalDate dateP;
    private int quantity;
    private Long productId;
    private String productName;

    public PurchasesDto() {}

    public PurchasesDto(Long id, LocalDate dateP, int quantity, Long productId, String productName) {
        this.id          = id;
        this.dateP       = dateP;
        this.quantity    = quantity;
        this.productId   = productId;
        this.productName = productName;
    }

    public Long getId()                  { return id; }
    public void setId(Long id)           { this.id = id; }

    public LocalDate getDateP()              { return dateP; }
    public void setDateP(LocalDate dateP)    { this.dateP = dateP; }

    public int getQuantity()              { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public Long getProductId()               { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }

    public String getProductName()               { return productName; }
    public void setProductName(String productName){ this.productName = productName; }
}
