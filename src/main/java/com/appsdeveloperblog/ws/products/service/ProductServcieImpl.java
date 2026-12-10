package com.appsdeveloperblog.ws.products.service;

import com.appsdeveloperblog.ws.products.dto.CreateProductRequestModel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@Service
public class ProductServcieImpl implements ProductService{

    private final KafkaTemplate<String, ProductCreatedEvent> kafkaTemplate;
    private final Logger logger = LoggerFactory.getLogger(ProductServcieImpl.class);

    public ProductServcieImpl(KafkaTemplate<String, ProductCreatedEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @Override
    public String createProduct(CreateProductRequestModel product) {

        String productId = UUID.randomUUID().toString();

        //Todo: Persist Product to database before publishing the event to Kafka topic

        ProductCreatedEvent productCreatedEvent = new ProductCreatedEvent(productId, product.title(), product.price(), product.quantity());

        //This is Asynchronous call to Kafka topic. It will not block the thread and will return immediately after sending the event to Kafka topic.
        //Also producer won't wait for the consumer to process the event. It will just send the event to Kafka topic and return immediately.
        //If publish fails we won't get any error
        //kafkaTemplate.send("product-created-events-topic", productId, productCreatedEvent);

        //lets call Synchronously to Kafka topic. It will block the thread until the event is sent to Kafka topic and we get a response from Kafka broker.
        //we will use CompletableFuture to send the event to Kafka topic and get the response from Kafka broker.
        CompletableFuture<SendResult<String, ProductCreatedEvent>> future = kafkaTemplate.send("product-created-events-topic", productId, productCreatedEvent);

        future.whenComplete((result, exception) -> {
            if (exception != null) {
                // Handle the exception
                logger.error("*******Failed to send event to Kafka topic: {}", exception.getMessage());
            } else {
                // Event sent successfully
                logger.info("*******Event sent to Kafka topic successfully: {}", result.getRecordMetadata());
            }
        });

        logger.info("******* Returning product id");
        future.join(); // Wait for the CompletableFuture to complete before returning the productId
        return productId;
    }
}
