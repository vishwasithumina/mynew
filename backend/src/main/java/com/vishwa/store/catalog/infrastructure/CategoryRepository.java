package com.vishwa.store.catalog.infrastructure;

import com.vishwa.store.catalog.domain.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface CategoryRepository extends JpaRepository<Category, UUID> {
    boolean existsByNameIgnoreCase(String name);
    boolean existsBySlug(String slug);
    boolean existsByNameIgnoreCaseAndIdNot(String name, UUID id);
    boolean existsBySlugAndIdNot(String slug, UUID id);
}
