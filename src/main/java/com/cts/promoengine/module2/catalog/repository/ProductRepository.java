package com.cts.promoengine.module2.catalog.repository;

import com.cts.promoengine.module2.catalog.entity.Product;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByNameContainingIgnoreCase(String keyword);
    List<Product> findByCategory_CategoryId(Long categoryId);
}
