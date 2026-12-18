package com.vishwa.store.catalog.api.dto;

import com.vishwa.store.catalog.domain.ProductStatus;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.util.UUID;

public record UpdateProductRequest(
    @NotBlank @Size(max = 120) String name,
    @NotBlank @Size(max = 64) String sku,
    @Size(max = 5000) String description,
    @NotNull @DecimalMin("0.00") @Digits(integer = 10, fraction = 2) BigDecimal price,
    @NotNull @PositiveOrZero Integer stockQuantity,
    @NotNull ProductStatus status,
    UUID categoryId
) {}
