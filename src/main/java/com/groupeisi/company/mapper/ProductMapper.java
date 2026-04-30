package com.groupeisi.company.mapper;

import com.groupeisi.company.dto.ProductDto;
import com.groupeisi.company.entities.Product;

public class ProductMapper {

    private ProductMapper() {}

    /** Entity → DTO */
    public static ProductDto toDto(Product product) {
        if (product == null) return null;
        return new ProductDto(
            product.getId(),
            product.getRef(),
            product.getName(),
            product.getStock()
        );
    }

    /** DTO → Entity */
    public static Product toEntity(ProductDto dto) {
        if (dto == null) return null;
        Product product = new Product();
        product.setId(dto.getId());
        product.setRef(dto.getRef());
        product.setName(dto.getName());
        product.setStock(dto.getStock());
        return product;
    }
}
