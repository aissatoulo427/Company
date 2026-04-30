package com.groupeisi.company.service;

import com.groupeisi.company.dto.ProductDto;
import java.util.List;
import java.util.Optional;

public interface IProductService {
    ProductDto save(ProductDto dto);
    ProductDto update(ProductDto dto);
    void delete(Long id);
    Optional<ProductDto> findById(Long id);
    List<ProductDto> findAll();
}
