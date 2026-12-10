package com.appsdeveloperblog.ws.products.controller;

import com.appsdeveloperblog.ws.products.dto.CreateProductRequestModel;
import com.appsdeveloperblog.ws.products.exception.GlobalException;
import com.appsdeveloperblog.ws.products.service.ProductService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;
import java.util.concurrent.ExecutionException;

@RestController
@RequestMapping("/products") //https://localhost:<port>>/products
public class ProductController {

    private final ProductService productService;
    private final Logger LOGGER = LoggerFactory.getLogger(ProductController.class);

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public ResponseEntity<Object> createProduct(@RequestBody CreateProductRequestModel product) {

        String productId = null;
        try {
            productId = productService.createProduct(product);
        } catch (Exception e) {
            LOGGER.error("Error creating product : {}", e.getMessage());
            GlobalException globalException = new GlobalException(new Date(), "Error creating product");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(globalException);
        }
        return ResponseEntity.status(HttpStatus.CREATED).body("Product created successfully with ID: " + productId);
    }

}

