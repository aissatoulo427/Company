package com.groupeisi.company.service;

import com.groupeisi.company.dao.IProductDao;
import com.groupeisi.company.dto.ProductDto;
import com.groupeisi.company.entities.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Tests unitaires - ProductService")
class ProductServiceTest {

    @Mock
    private IProductDao productDao;

    private ProductService productService;

    @BeforeEach
    void setUp() {
        productService = new ProductService(productDao);
    }

    // ===== save =====
    @Test
    @DisplayName("save() - doit persister et retourner le DTO")
    void save_shouldReturnSavedDto() {
        Product saved = new Product("REF-001", "Laptop", 10);
        saved.setId(1L);
        when(productDao.save(any(Product.class))).thenReturn(saved);

        ProductDto dto = new ProductDto(null, "REF-001", "Laptop", 10);
        ProductDto result = productService.save(dto);

        assertNotNull(result);
        assertEquals(1L,       result.getId());
        assertEquals("REF-001", result.getRef());
        assertEquals("Laptop",  result.getName());
        assertEquals(10,        result.getStock());
        verify(productDao, times(1)).save(any(Product.class));
    }

    // ===== findAll =====
    @Test
    @DisplayName("findAll() - doit retourner la liste complète")
    void findAll_shouldReturnAllProducts() {
        Product p1 = new Product("R1", "P1", 5);  p1.setId(1L);
        Product p2 = new Product("R2", "P2", 20); p2.setId(2L);
        when(productDao.findAll()).thenReturn(List.of(p1, p2));

        List<ProductDto> result = productService.findAll();

        assertEquals(2, result.size());
        assertEquals("P1", result.get(0).getName());
        assertEquals("P2", result.get(1).getName());
    }

    // ===== findAll vide =====
    @Test
    @DisplayName("findAll() - doit retourner une liste vide si aucun produit")
    void findAll_emptyList() {
        when(productDao.findAll()).thenReturn(List.of());
        assertTrue(productService.findAll().isEmpty());
    }

    // ===== findById =====
    @Test
    @DisplayName("findById() - doit retourner le DTO si trouvé")
    void findById_found() {
        Product p = new Product("R1", "Tablet", 3); p.setId(1L);
        when(productDao.findById(1L)).thenReturn(Optional.of(p));

        Optional<ProductDto> result = productService.findById(1L);

        assertTrue(result.isPresent());
        assertEquals("Tablet", result.get().getName());
    }

    @Test
    @DisplayName("findById() - doit retourner empty si non trouvé")
    void findById_notFound() {
        when(productDao.findById(99L)).thenReturn(Optional.empty());
        assertTrue(productService.findById(99L).isEmpty());
    }

    // ===== update =====
    @Test
    @DisplayName("update() - doit mettre à jour et retourner le DTO")
    void update_shouldReturnUpdatedDto() {
        Product updated = new Product("R1", "Laptop Pro", 15); updated.setId(1L);
        when(productDao.update(any(Product.class))).thenReturn(updated);

        ProductDto dto = new ProductDto(1L, "R1", "Laptop Pro", 15);
        ProductDto result = productService.update(dto);

        assertEquals("Laptop Pro", result.getName());
        assertEquals(15, result.getStock());
        verify(productDao, times(1)).update(any(Product.class));
    }

    // ===== delete =====
    @Test
    @DisplayName("delete() - doit appeler dao.delete()")
    void delete_shouldInvokeDao() {
        doNothing().when(productDao).delete(1L);
        productService.delete(1L);
        verify(productDao, times(1)).delete(1L);
    }
}
