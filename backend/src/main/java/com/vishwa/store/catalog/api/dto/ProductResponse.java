package com.vishwa.store.catalog.api.dto;

import com.vishwa.store.catalog.domain.ProductStatus;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record ProductResponse(
    UUID id,
    String name,
    String sku,
    String description,
    BigDecimal price,
    int stockQuantity,
    ProductStatus status,
    UUID categoryId,
    String categoryName,
    Instant createdAt,
    Instant updatedAt
) {}
