package com.vishwa.store.catalog.application;

import com.vishwa.store.catalog.api.dto.CreateProductRequest;
import com.vishwa.store.catalog.domain.Product;
import com.vishwa.store.catalog.domain.ProductStatus;
import com.vishwa.store.catalog.infrastructure.CategoryRepository;
import com.vishwa.store.catalog.infrastructure.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.math.BigDecimal;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {
    @Mock ProductRepository products;
    @Mock CategoryRepository categories;
    @InjectMocks ProductService service;

    @Test
    void createRejectsDuplicateSku() {
        when(products.existsBySku("SKU-1")).thenReturn(true);
        CreateProductRequest request = new CreateProductRequest(
            "Test product", "SKU-1", null, new BigDecimal("10.00"), 2, ProductStatus.ACTIVE, null);

        assertThrows(DuplicateSkuException.class, () -> service.create(request));
        verify(products, never()).save(any(Product.class));
    }

    @Test
    void getThrowsWhenProductDoesNotExist() {
        var id = java.util.UUID.randomUUID();
        when(products.findById(id)).thenReturn(Optional.empty());
        assertThrows(ProductNotFoundException.class, () -> service.get(id));
    }
}
