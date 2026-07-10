package com.app.order.dto;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class CartItemRequest {
    private String productId;
    private Integer quantity;
}
