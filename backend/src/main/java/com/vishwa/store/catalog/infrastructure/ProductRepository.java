package com.vishwa.store.catalog.infrastructure;

import com.vishwa.store.catalog.domain.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface ProductRepository extends JpaRepository<Product, UUID> {
    boolean existsBySku(String sku);
    boolean existsBySkuAndIdNot(String sku, UUID id);
    boolean existsByCategoryId(UUID categoryId);
}
