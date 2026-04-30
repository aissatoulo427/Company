package com.groupeisi.company.service;

import com.groupeisi.company.dto.SalesDto;
import java.util.List;
import java.util.Optional;

public interface ISalesService {
    SalesDto save(SalesDto dto);
    SalesDto update(SalesDto dto);
    void delete(Long id);
    Optional<SalesDto> findById(Long id);
    List<SalesDto> findAll();
}
