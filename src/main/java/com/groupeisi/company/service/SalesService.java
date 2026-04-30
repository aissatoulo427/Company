package com.groupeisi.company.service;

import com.groupeisi.company.dao.IProductDao;
import com.groupeisi.company.dao.ISalesDao;
import com.groupeisi.company.dao.ProductDao;
import com.groupeisi.company.dao.SalesDao;
import com.groupeisi.company.dto.SalesDto;
import com.groupeisi.company.entities.Product;
import com.groupeisi.company.entities.Sales;
import com.groupeisi.company.mapper.SalesMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class SalesService implements ISalesService {

    private static final Logger log = LoggerFactory.getLogger(SalesService.class);

    private final ISalesDao   salesDao;
    private final IProductDao productDao;

    public SalesService() {
        this.salesDao   = new SalesDao();
        this.productDao = new ProductDao();
    }

    // Constructor for injection (tests)
    public SalesService(ISalesDao salesDao, IProductDao productDao) {
        this.salesDao   = salesDao;
        this.productDao = productDao;
    }

    @Override
    public SalesDto save(SalesDto dto) {
        log.info("Service - Sauvegarde vente pour produit id={}", dto.getProductId());
        Product product = productDao.findById(dto.getProductId())
                .orElseThrow(() -> new IllegalArgumentException("Produit introuvable id=" + dto.getProductId()));
        Sales entity = SalesMapper.toEntity(dto, product);
        Sales saved  = salesDao.save(entity);
        return SalesMapper.toDto(saved);
    }

    @Override
    public SalesDto update(SalesDto dto) {
        log.info("Service - Mise à jour vente id={}", dto.getId());
        Product product = productDao.findById(dto.getProductId())
                .orElseThrow(() -> new IllegalArgumentException("Produit introuvable id=" + dto.getProductId()));
        Sales entity  = SalesMapper.toEntity(dto, product);
        Sales updated = salesDao.update(entity);
        return SalesMapper.toDto(updated);
    }

    @Override
    public void delete(Long id) {
        log.info("Service - Suppression vente id={}", id);
        salesDao.delete(id);
    }

    @Override
    public Optional<SalesDto> findById(Long id) {
        log.debug("Service - Recherche vente id={}", id);
        return salesDao.findById(id).map(SalesMapper::toDto);
    }

    @Override
    public List<SalesDto> findAll() {
        log.debug("Service - Liste de toutes les ventes");
        return salesDao.findAll()
                .stream()
                .map(SalesMapper::toDto)
                .collect(Collectors.toList());
    }
}
