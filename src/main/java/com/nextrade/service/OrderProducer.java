package com.nextrade.service;

import com.nextrade.engine.model.Order;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderProducer {

    private final KafkaTemplate<String, Order> kafkaTemplate;

    public OrderProducer(KafkaTemplate<String, Order> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendOrder(Order order) {
        System.out.println("📤 Kafka'ya gönderiliyor: " + order.getId());

        kafkaTemplate.send("order-topic", order.getId(), order);
    }
}