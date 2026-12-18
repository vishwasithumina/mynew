package com.vishwa.store.catalog.application;

public class DuplicateCategoryException extends RuntimeException {
    public DuplicateCategoryException(String field, String value) {
        super("A category with " + field + " '" + value + "' already exists");
    }
}
