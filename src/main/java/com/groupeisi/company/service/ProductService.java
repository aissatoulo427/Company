package com.groupeisi.company.service;

import com.groupeisi.company.dao.IProductDao;
import com.groupeisi.company.dao.ProductDao;
import com.groupeisi.company.dto.ProductDto;
import com.groupeisi.company.entities.Product;
import com.groupeisi.company.mapper.ProductMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class ProductService implements IProductService {

    private static final Logger log = LoggerFactory.getLogger(ProductService.class);

    private final IProductDao productDao;

    public ProductService() {
        this.productDao = new ProductDao();
    }

    // Constructor for injection (tests)
    public ProductService(IProductDao productDao) {
        this.productDao = productDao;
    }

    @Override
    public ProductDto save(ProductDto dto) {
        log.info("Service - Sauvegarde produit : {}", dto.getRef());
        Product entity = ProductMapper.toEntity(dto);
        Product saved  = productDao.save(entity);
        return ProductMapper.toDto(saved);
    }

    @Override
    public ProductDto update(ProductDto dto) {
        log.info("Service - Mise à jour produit id={}", dto.getId());
        Product entity  = ProductMapper.toEntity(dto);
        Product updated = productDao.update(entity);
        return ProductMapper.toDto(updated);
    }

    @Override
    public void delete(Long id) {
        log.info("Service - Suppression produit id={}", id);
        productDao.delete(id);
    }

    @Override
    public Optional<ProductDto> findById(Long id) {
        log.debug("Service - Recherche produit id={}", id);
        return productDao.findById(id).map(ProductMapper::toDto);
    }

    @Override
    public List<ProductDto> findAll() {
        log.debug("Service - Liste de tous les produits");
        return productDao.findAll()
                .stream()
                .map(ProductMapper::toDto)
                .collect(Collectors.toList());
    }
}
