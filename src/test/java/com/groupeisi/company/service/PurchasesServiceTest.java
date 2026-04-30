package com.groupeisi.company.service;

import com.groupeisi.company.dao.IProductDao;
import com.groupeisi.company.dao.IPurchasesDao;
import com.groupeisi.company.dto.PurchasesDto;
import com.groupeisi.company.entities.Product;
import com.groupeisi.company.entities.Purchases;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Tests unitaires - PurchasesService")
class PurchasesServiceTest {

    @Mock private IPurchasesDao purchasesDao;
    @Mock private IProductDao   productDao;

    private PurchasesService purchasesService;

    private Product   product;
    private Purchases purchase;

    @BeforeEach
    void setUp() {
        purchasesService = new PurchasesService(purchasesDao, productDao);
        product  = new Product("R1", "Laptop", 50); product.setId(1L);
        purchase = new Purchases(LocalDate.of(2026, 4, 30), 5, product); purchase.setId(1L);
    }

    @Test
    @DisplayName("save() - doit créer un achat et retourner le DTO")
    void save_shouldReturnDto() {
        when(productDao.findById(1L)).thenReturn(Optional.of(product));
        when(purchasesDao.save(any(Purchases.class))).thenReturn(purchase);

        PurchasesDto dto = new PurchasesDto(null, LocalDate.of(2026,4,30), 5, 1L, null);
        PurchasesDto result = purchasesService.save(dto);

        assertNotNull(result);
        assertEquals(5, result.getQuantity());
        assertEquals("Laptop", result.getProductName());
        verify(purchasesDao).save(any(Purchases.class));
    }

    @Test
    @DisplayName("save() - doit lever une exception si produit introuvable")
    void save_productNotFound_throwsException() {
        when(productDao.findById(99L)).thenReturn(Optional.empty());
        PurchasesDto dto = new PurchasesDto(null, LocalDate.now(), 3, 99L, null);
        assertThrows(IllegalArgumentException.class, () -> purchasesService.save(dto));
    }

    @Test
    @DisplayName("findAll() - doit retourner tous les achats")
    void findAll_shouldReturnList() {
        when(purchasesDao.findAll()).thenReturn(List.of(purchase));
        List<PurchasesDto> result = purchasesService.findAll();
        assertEquals(1, result.size());
        assertEquals(5, result.get(0).getQuantity());
    }

    @Test
    @DisplayName("delete() - doit appeler dao.delete()")
    void delete_shouldInvokeDao() {
        doNothing().when(purchasesDao).delete(1L);
        purchasesService.delete(1L);
        verify(purchasesDao, times(1)).delete(1L);
    }

    @Test
    @DisplayName("findById() - doit retourner le DTO si trouvé")
    void findById_found() {
        when(purchasesDao.findById(1L)).thenReturn(Optional.of(purchase));
        Optional<PurchasesDto> result = purchasesService.findById(1L);
        assertTrue(result.isPresent());
        assertEquals(1L, result.get().getId());
    }
}
