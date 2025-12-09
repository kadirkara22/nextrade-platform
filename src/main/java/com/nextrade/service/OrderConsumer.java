package com.nextrade.service;

import com.nextrade.engine.model.Order;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OrderConsumer {

    private final OrderMatchingService matchingService;

    public OrderConsumer(OrderMatchingService matchingService) {
        this.matchingService = matchingService;
    }


    @KafkaListener(topics = "order-topic", groupId = "nextrade-group")
    public void consume(Order order) {
        System.out.println("📥 Kafka'dan geldi: " + order.getId());


        matchingService.placeOrder(order);
    }
}