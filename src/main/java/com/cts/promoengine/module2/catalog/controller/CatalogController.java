package com.cts.promoengine.module2.catalog.controller;

import com.cts.promoengine.common.dto.ApiResponse;
import com.cts.promoengine.module2.catalog.dto.CreateCategoryRequest;
import com.cts.promoengine.module2.catalog.dto.CreateProductRequest;
import com.cts.promoengine.module2.catalog.entity.Category;
import com.cts.promoengine.module2.catalog.entity.Product;
import com.cts.promoengine.module2.catalog.service.CatalogService;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/catalog")
@RequiredArgsConstructor
public class CatalogController {

    private final CatalogService catalogService;

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/categories")
    public ResponseEntity<ApiResponse<Category>> createCategory(@Valid @RequestBody CreateCategoryRequest request) {
        return ResponseEntity.ok(ApiResponse.<Category>builder()
                .success(true)
                .message("Category created")
                .data(catalogService.createCategory(request))
                .build());
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/products")
    public ResponseEntity<ApiResponse<Product>> createProduct(@Valid @RequestBody CreateProductRequest request) {
        return ResponseEntity.ok(ApiResponse.<Product>builder()
                .success(true)
                .message("Product created")
                .data(catalogService.createProduct(request))
                .build());
    }

    @GetMapping("/products")
    public ResponseEntity<ApiResponse<List<Product>>> searchProducts(@RequestParam(required = false) String q) {
        return ResponseEntity.ok(ApiResponse.<List<Product>>builder()
                .success(true)
                .message("Products fetched")
                .data(catalogService.searchProducts(q))
                .build());
    }

    @GetMapping("/categories")
    public ResponseEntity<ApiResponse<List<Category>>> searchCategories(@RequestParam(required = false) String q) {
        return ResponseEntity.ok(ApiResponse.<List<Category>>builder()
                .success(true)
                .message("Categories fetched")
                .data(catalogService.searchCategories(q))
                .build());
    }
}
