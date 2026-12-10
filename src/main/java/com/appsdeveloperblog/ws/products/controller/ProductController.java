package com.appsdeveloperblog.ws.products.controller;

import com.appsdeveloperblog.ws.products.dto.CreateProductRequestModel;
import com.appsdeveloperblog.ws.products.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/products") //https://localhost:<port>>/products
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public ResponseEntity<String> createProduct(@RequestBody CreateProductRequestModel product) {

        String productId = productService.createProduct(product);
        return ResponseEntity.status(HttpStatus.CREATED).body("Product created successfully with ID: " + productId);
    }

}

