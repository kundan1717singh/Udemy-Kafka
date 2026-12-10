package com.appsdeveloperblog.ws.products.service;

import java.math.BigDecimal;

public record ProductCreatedEvent(String productId, String title, BigDecimal price, Integer quantity
){
    public ProductCreatedEvent() {
        this(null, null, null, null);
    }
}
