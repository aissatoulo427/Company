package com.groupeisi.company.mapper;

import com.groupeisi.company.dto.SalesDto;
import com.groupeisi.company.entities.Product;
import com.groupeisi.company.entities.Sales;

public class SalesMapper {

    private SalesMapper() {}

    /** Entity → DTO */
    public static SalesDto toDto(Sales sales) {
        if (sales == null) return null;
        String productName = (sales.getProduct() != null) ? sales.getProduct().getName() : null;
        Long   productId   = (sales.getProduct() != null) ? sales.getProduct().getId()   : null;
        return new SalesDto(
            sales.getId(),
            sales.getDateS(),
            sales.getQuantity(),
            productId,
            productName
        );
    }

    /** DTO → Entity (product must be loaded separately) */
    public static Sales toEntity(SalesDto dto, Product product) {
        if (dto == null) return null;
        Sales sales = new Sales();
        sales.setId(dto.getId());
        sales.setDateS(dto.getDateS());
        sales.setQuantity(dto.getQuantity());
        sales.setProduct(product);
        return sales;
    }
}
