package com.appsdeveloperblog.ws.products.dto;

import java.math.BigDecimal;

public record CreateProductRequestModel(
    String title,
    BigDecimal price,
    Integer quantity
) {
}