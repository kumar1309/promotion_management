package com.cts.promoengine.module2.catalog.service;

import com.cts.promoengine.common.exception.ResourceNotFoundException;
import com.cts.promoengine.module2.catalog.dto.CreateCategoryRequest;
import com.cts.promoengine.module2.catalog.dto.CreateProductRequest;
import com.cts.promoengine.module2.catalog.entity.Category;
import com.cts.promoengine.module2.catalog.entity.Product;
import com.cts.promoengine.module2.catalog.repository.CategoryRepository;
import com.cts.promoengine.module2.catalog.repository.ProductRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CatalogService {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    public Category createCategory(CreateCategoryRequest request) {
        Category category = new Category();
        category.setCategoryName(request.getCategoryName());
        return categoryRepository.save(category);
    }

    public Product createProduct(CreateProductRequest request) {
        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));

        Product product = new Product();
        product.setCategory(category);
        product.setName(request.getName());
        product.setSku(request.getSku());
        product.setPrice(request.getPrice());
        product.setImageUrl(request.getImageUrl());
        return productRepository.save(product);
    }

    public List<Product> searchProducts(String keyword) {
        return productRepository.findByNameContainingIgnoreCase(keyword == null ? "" : keyword);
    }

    public List<Category> searchCategories(String keyword) {
        return categoryRepository.findByCategoryNameContainingIgnoreCase(keyword == null ? "" : keyword);
    }
}
