package com.groupeisi.company.dao;

import com.groupeisi.company.entities.Sales;
import java.util.List;
import java.util.Optional;

public interface ISalesDao {
    Sales save(Sales sale);
    Sales update(Sales sale);
    void delete(Long id);
    Optional<Sales> findById(Long id);
    List<Sales> findAll();
}
