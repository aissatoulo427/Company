package com.groupeisi.company.service;

import com.groupeisi.company.dto.PurchasesDto;
import java.util.List;
import java.util.Optional;

public interface IPurchasesService {
    PurchasesDto save(PurchasesDto dto);
    PurchasesDto update(PurchasesDto dto);
    void delete(Long id);
    Optional<PurchasesDto> findById(Long id);
    List<PurchasesDto> findAll();
}
