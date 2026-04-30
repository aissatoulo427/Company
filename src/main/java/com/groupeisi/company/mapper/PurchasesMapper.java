package com.groupeisi.company.mapper;

import com.groupeisi.company.dto.PurchasesDto;
import com.groupeisi.company.entities.Product;
import com.groupeisi.company.entities.Purchases;

public class PurchasesMapper {

    private PurchasesMapper() {}

    /** Entity → DTO */
    public static PurchasesDto toDto(Purchases purchases) {
        if (purchases == null) return null;
        String productName = (purchases.getProduct() != null) ? purchases.getProduct().getName() : null;
        Long   productId   = (purchases.getProduct() != null) ? purchases.getProduct().getId()   : null;
        return new PurchasesDto(
            purchases.getId(),
            purchases.getDateP(),
            purchases.getQuantity(),
            productId,
            productName
        );
    }

    /** DTO → Entity (product must be loaded separately) */
    public static Purchases toEntity(PurchasesDto dto, Product product) {
        if (dto == null) return null;
        Purchases purchases = new Purchases();
        purchases.setId(dto.getId());
        purchases.setDateP(dto.getDateP());
        purchases.setQuantity(dto.getQuantity());
        purchases.setProduct(product);
        return purchases;
    }
}
