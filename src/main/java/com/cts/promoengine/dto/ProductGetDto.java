package com.cts.promoengine.dto;

import java.math.BigDecimal;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ProductGetDto {
    private Long productId;
    private Long categoryId;
    private String categoryName;
    private String name;
    private String sku;
    private BigDecimal price;
    private String imageUrl;
}
