package com.groupeisi.company.dao;

import com.groupeisi.company.entities.Purchases;
import java.util.List;
import java.util.Optional;

public interface IPurchasesDao {
    Purchases save(Purchases purchase);
    Purchases update(Purchases purchase);
    void delete(Long id);
    Optional<Purchases> findById(Long id);
    List<Purchases> findAll();
}
