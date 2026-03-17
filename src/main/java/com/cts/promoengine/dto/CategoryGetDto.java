package com.cts.promoengine.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CategoryGetDto {
    private Long categoryId;
    private String categoryName;
}
