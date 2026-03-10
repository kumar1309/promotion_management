package com.cts.promoengine.module6.redemption.dto;

import jakarta.validation.constraints.NotEmpty;
import java.util.List;
import lombok.Data;

@Data
public class CheckoutRequest {
    @NotEmpty
    private List<CartLine> items;
    private String couponCode;

    @Data
    public static class CartLine {
        private Long productId;
        private Integer quantity;
    }
}
