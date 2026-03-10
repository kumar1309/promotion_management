package com.cts.promoengine.module2.catalog.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import com.cts.promoengine.common.exception.ResourceNotFoundException;
import com.cts.promoengine.module2.catalog.dto.CreateProductRequest;
import com.cts.promoengine.module2.catalog.entity.Category;
import com.cts.promoengine.module2.catalog.entity.Product;
import com.cts.promoengine.module2.catalog.repository.CategoryRepository;
import com.cts.promoengine.module2.catalog.repository.ProductRepository;
import java.math.BigDecimal;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class CatalogServiceTest {

    @Mock
    private CategoryRepository categoryRepository;
    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private CatalogService catalogService;

    @Test
    void createProduct_ShouldThrowWhenCategoryMissing() {
        CreateProductRequest request = new CreateProductRequest();
        request.setCategoryId(99L);
        when(categoryRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> catalogService.createProduct(request));
    }

    @Test
    void createProduct_ShouldSaveProduct() {
        CreateProductRequest request = new CreateProductRequest();
        request.setCategoryId(1L);
        request.setName("Product A");
        request.setSku("PA-1");
        request.setPrice(BigDecimal.TEN);

        Category category = new Category();
        category.setCategoryId(1L);

        Product saved = new Product();
        saved.setProductId(10L);

        when(categoryRepository.findById(1L)).thenReturn(Optional.of(category));
        when(productRepository.save(any(Product.class))).thenReturn(saved);

        Product result = catalogService.createProduct(request);

        assertEquals(10L, result.getProductId());
    }
}
