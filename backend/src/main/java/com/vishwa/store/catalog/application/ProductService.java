package com.vishwa.store.catalog.application;

import com.vishwa.store.catalog.api.dto.*;
import com.vishwa.store.catalog.domain.Product;
import com.vishwa.store.catalog.infrastructure.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class ProductService {
    private final ProductRepository products;

    public ProductService(ProductRepository products) {
        this.products = products;
    }

    public Page<ProductResponse> list(Pageable pageable) {
        return products.findAll(pageable).map(this::toResponse);
    }

    public ProductResponse get(UUID id) {
        return toResponse(findProduct(id));
    }

    @Transactional
    public ProductResponse create(CreateProductRequest request) {
        String sku = request.sku().trim();
        if (products.existsBySku(sku)) {
            throw new DuplicateSkuException(sku);
        }
        Product product = new Product(request.name().trim(), sku,
            request.description(), request.price(), request.stockQuantity(), request.status());
        return toResponse(products.save(product));
    }

    @Transactional
    public ProductResponse update(UUID id, UpdateProductRequest request) {
        Product product = findProduct(id);
        String sku = request.sku().trim();
        if (products.existsBySkuAndIdNot(sku, id)) {
            throw new DuplicateSkuException(sku);
        }
        product.update(request.name().trim(), sku, request.description(),
            request.price(), request.stockQuantity(), request.status());
        return toResponse(products.save(product));
    }

    @Transactional
    public void delete(UUID id) {
        products.delete(findProduct(id));
    }

    private Product findProduct(UUID id) {
        return products.findById(id).orElseThrow(() -> new ProductNotFoundException(id));
    }

    private ProductResponse toResponse(Product product) {
        return new ProductResponse(product.getId(), product.getName(), product.getSku(),
            product.getDescription(), product.getPrice(), product.getStockQuantity(),
            product.getStatus(), product.getCreatedAt(), product.getUpdatedAt());
    }
}
