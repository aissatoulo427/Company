package com.groupeisi.company.service;

import com.groupeisi.company.dao.IProductDao;
import com.groupeisi.company.dao.ISalesDao;
import com.groupeisi.company.dto.SalesDto;
import com.groupeisi.company.entities.Product;
import com.groupeisi.company.entities.Sales;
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
@DisplayName("Tests unitaires - SalesService")
class SalesServiceTest {

    @Mock private ISalesDao   salesDao;
    @Mock private IProductDao productDao;

    private SalesService salesService;

    private Product product;
    private Sales   sale;

    @BeforeEach
    void setUp() {
        salesService = new SalesService(salesDao, productDao);
        product = new Product("R1", "Laptop", 50); product.setId(1L);
        sale    = new Sales(LocalDate.of(2026, 4, 30), 3, product); sale.setId(1L);
    }

    @Test
    @DisplayName("save() - doit créer une vente et retourner le DTO")
    void save_shouldReturnDto() {
        when(productDao.findById(1L)).thenReturn(Optional.of(product));
        when(salesDao.save(any(Sales.class))).thenReturn(sale);

        SalesDto dto = new SalesDto(null, LocalDate.of(2026,4,30), 3, 1L, null);
        SalesDto result = salesService.save(dto);

        assertNotNull(result);
        assertEquals(3, result.getQuantity());
        assertEquals("Laptop", result.getProductName());
        verify(salesDao).save(any(Sales.class));
    }

    @Test
    @DisplayName("save() - doit lever une exception si produit introuvable")
    void save_productNotFound_throwsException() {
        when(productDao.findById(99L)).thenReturn(Optional.empty());
        SalesDto dto = new SalesDto(null, LocalDate.now(), 2, 99L, null);
        assertThrows(IllegalArgumentException.class, () -> salesService.save(dto));
    }

    @Test
    @DisplayName("findAll() - doit retourner toutes les ventes")
    void findAll_shouldReturnList() {
        when(salesDao.findAll()).thenReturn(List.of(sale));
        List<SalesDto> result = salesService.findAll();
        assertEquals(1, result.size());
        assertEquals(3, result.get(0).getQuantity());
    }

    @Test
    @DisplayName("delete() - doit appeler dao.delete()")
    void delete_shouldInvokeDao() {
        doNothing().when(salesDao).delete(1L);
        salesService.delete(1L);
        verify(salesDao, times(1)).delete(1L);
    }

    @Test
    @DisplayName("findById() - doit retourner le DTO si trouvé")
    void findById_found() {
        when(salesDao.findById(1L)).thenReturn(Optional.of(sale));
        Optional<SalesDto> result = salesService.findById(1L);
        assertTrue(result.isPresent());
        assertEquals(1L, result.get().getId());
    }

    @Test
    @DisplayName("findById() - doit retourner empty si non trouvé")
    void findById_notFound() {
        when(salesDao.findById(99L)).thenReturn(Optional.empty());
        assertTrue(salesService.findById(99L).isEmpty());
    }
}
