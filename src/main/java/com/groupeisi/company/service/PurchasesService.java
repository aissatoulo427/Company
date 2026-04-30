package com.groupeisi.company.service;

import com.groupeisi.company.dao.IProductDao;
import com.groupeisi.company.dao.IPurchasesDao;
import com.groupeisi.company.dao.ProductDao;
import com.groupeisi.company.dao.PurchasesDao;
import com.groupeisi.company.dto.PurchasesDto;
import com.groupeisi.company.entities.Product;
import com.groupeisi.company.entities.Purchases;
import com.groupeisi.company.mapper.PurchasesMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class PurchasesService implements IPurchasesService {

    private static final Logger log = LoggerFactory.getLogger(PurchasesService.class);

    private final IPurchasesDao purchasesDao;
    private final IProductDao   productDao;

    public PurchasesService() {
        this.purchasesDao = new PurchasesDao();
        this.productDao   = new ProductDao();
    }

    // Constructor for injection (tests)
    public PurchasesService(IPurchasesDao purchasesDao, IProductDao productDao) {
        this.purchasesDao = purchasesDao;
        this.productDao   = productDao;
    }

    @Override
    public PurchasesDto save(PurchasesDto dto) {
        log.info("Service - Sauvegarde achat pour produit id={}", dto.getProductId());
        Product product = productDao.findById(dto.getProductId())
                .orElseThrow(() -> new IllegalArgumentException("Produit introuvable id=" + dto.getProductId()));
        Purchases entity = PurchasesMapper.toEntity(dto, product);
        Purchases saved  = purchasesDao.save(entity);
        return PurchasesMapper.toDto(saved);
    }

    @Override
    public PurchasesDto update(PurchasesDto dto) {
        log.info("Service - Mise à jour achat id={}", dto.getId());
        Product product = productDao.findById(dto.getProductId())
                .orElseThrow(() -> new IllegalArgumentException("Produit introuvable id=" + dto.getProductId()));
        Purchases entity  = PurchasesMapper.toEntity(dto, product);
        Purchases updated = purchasesDao.update(entity);
        return PurchasesMapper.toDto(updated);
    }

    @Override
    public void delete(Long id) {
        log.info("Service - Suppression achat id={}", id);
        purchasesDao.delete(id);
    }

    @Override
    public Optional<PurchasesDto> findById(Long id) {
        log.debug("Service - Recherche achat id={}", id);
        return purchasesDao.findById(id).map(PurchasesMapper::toDto);
    }

    @Override
    public List<PurchasesDto> findAll() {
        log.debug("Service - Liste de tous les achats");
        return purchasesDao.findAll()
                .stream()
                .map(PurchasesMapper::toDto)
                .collect(Collectors.toList());
    }
}
