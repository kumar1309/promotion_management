package com.cts.promoengine.module2.catalog.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import lombok.Data;

@Data
public class CreateProductRequest {
    @NotNull
    private Long categoryId;
    @NotBlank
    private String name;
    @NotBlank
    private String sku;
    @NotNull
    private BigDecimal price;
    private String imageUrl;
}
