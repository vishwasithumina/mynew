package com.vishwa.store.catalog.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateCategoryRequest(
    @NotBlank @Size(max = 100) String name,
    @NotBlank @Size(max = 120) String slug,
    @Size(max = 1000) String description,
    boolean active
) {}
