package com.vishwa.store.catalog.application;

import com.vishwa.store.catalog.infrastructure.CategoryRepository;
import com.vishwa.store.catalog.infrastructure.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.UUID;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CategoryServiceTest {
    @Mock CategoryRepository categories;
    @Mock ProductRepository products;
    @InjectMocks CategoryService service;

    @Test
    void deleteRejectsCategoryAssignedToProducts() {
        UUID id = UUID.randomUUID();
        var category = mock(com.vishwa.store.catalog.domain.Category.class);
        when(categories.findById(id)).thenReturn(java.util.Optional.of(category));
        when(products.existsByCategoryId(id)).thenReturn(true);

        assertThrows(CategoryInUseException.class, () -> service.delete(id));
        verify(categories, never()).delete(any());
    }

    @Test
    void deleteRemovesUnusedCategory() {
        UUID id = UUID.randomUUID();
        var category = mock(com.vishwa.store.catalog.domain.Category.class);
        when(categories.findById(id)).thenReturn(java.util.Optional.of(category));
        when(products.existsByCategoryId(id)).thenReturn(false);

        service.delete(id);
        verify(categories).delete(category);
    }
}
