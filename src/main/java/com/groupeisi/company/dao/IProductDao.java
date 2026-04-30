package com.groupeisi.company.dao;

import com.groupeisi.company.entities.Product;
import java.util.List;
import java.util.Optional;

public interface IProductDao {
    Product save(Product product);
    Product update(Product product);
    void delete(Long id);
    Optional<Product> findById(Long id);
    List<Product> findAll();
}
