package com.vishwa.store.catalog.application;

import java.util.UUID;

public class CategoryInUseException extends RuntimeException {
    public CategoryInUseException(UUID id) {
        super("Category cannot be deleted while products are assigned to it: " + id);
    }
}
