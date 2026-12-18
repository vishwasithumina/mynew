package com.vishwa.store.catalog.application;

import com.vishwa.store.catalog.api.dto.*;
import com.vishwa.store.catalog.domain.Category;
import com.vishwa.store.catalog.infrastructure.CategoryRepository;
import com.vishwa.store.catalog.infrastructure.ProductRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class CategoryService {
    private final CategoryRepository categories;
    private final ProductRepository products;

    public CategoryService(CategoryRepository categories, ProductRepository products) {
        this.categories = categories;
        this.products = products;
    }

    public List<CategoryResponse> list() {
        return categories.findAll(Sort.by(Sort.Direction.ASC, "name")).stream()
            .map(this::toResponse).toList();
    }

    public CategoryResponse get(UUID id) {
        return toResponse(findCategory(id));
    }

    @Transactional
    public CategoryResponse create(CreateCategoryRequest request) {
        String name = request.name().trim();
        String slug = request.slug().trim().toLowerCase();
        if (categories.existsByNameIgnoreCase(name)) throw new DuplicateCategoryException("name", name);
        if (categories.existsBySlug(slug)) throw new DuplicateCategoryException("slug", slug);
        return toResponse(categories.save(new Category(name, slug, request.description(), request.active())));
    }

    @Transactional
    public CategoryResponse update(UUID id, UpdateCategoryRequest request) {
        Category category = findCategory(id);
        String name = request.name().trim();
        String slug = request.slug().trim().toLowerCase();
        if (categories.existsByNameIgnoreCaseAndIdNot(name, id)) throw new DuplicateCategoryException("name", name);
        if (categories.existsBySlugAndIdNot(slug, id)) throw new DuplicateCategoryException("slug", slug);
        category.update(name, slug, request.description(), request.active());
        return toResponse(categories.save(category));
    }

    @Transactional
    public void delete(UUID id) {
        Category category = findCategory(id);
        if (products.existsByCategoryId(id)) throw new CategoryInUseException(id);
        categories.delete(category);
    }

    private Category findCategory(UUID id) {
        return categories.findById(id).orElseThrow(() -> new CategoryNotFoundException(id));
    }

    private CategoryResponse toResponse(Category category) {
        return new CategoryResponse(category.getId(), category.getName(), category.getSlug(),
            category.getDescription(), category.isActive(), category.getCreatedAt(), category.getUpdatedAt());
    }
}
