package com.appsdeveloperblog.ws.products.service;

import com.appsdeveloperblog.ws.products.dto.CreateProductRequestModel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

@Service
public class ProductServcieImpl implements ProductService{

    private final KafkaTemplate<String, ProductCreatedEvent> kafkaTemplate;
    private final Logger logger = LoggerFactory.getLogger(ProductServcieImpl.class);

    public ProductServcieImpl(KafkaTemplate<String, ProductCreatedEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @Override
    public String createProduct(CreateProductRequestModel product) throws ExecutionException, InterruptedException {

        String productId = UUID.randomUUID().toString();

        //Todo: Persist Product to database before publishing the event to Kafka topic

        ProductCreatedEvent productCreatedEvent = new ProductCreatedEvent(productId, product.title(), product.price(), product.quantity());

        logger.info("Before publishing a ProductCreatedEvent"  );

        SendResult<String, ProductCreatedEvent> result = kafkaTemplate
                                                            //.send("product-created-events-
                                                            .send("topic2", productId, productCreatedEvent)
                                                            .get();

        logger.info("Partition: {}", result.getRecordMetadata().partition());
        logger.info("Topic: {}", result.getRecordMetadata().topic());
        logger.info("Offset: {}", result.getRecordMetadata().offset());

        logger.info("******* Returning product id");
        return productId;
    }
}
