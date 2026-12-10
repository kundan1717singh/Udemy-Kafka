package com.appsdeveloperblog.ws.products.service;

import com.appsdeveloperblog.ws.products.dto.CreateProductRequestModel;

public interface ProductService {
    String createProduct(CreateProductRequestModel product);
}
