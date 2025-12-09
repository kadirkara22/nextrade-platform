package com.nextrade.controller;

import com.nextrade.engine.model.Order;
import com.nextrade.service.OrderProducer;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.UUID;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderProducer orderProducer;

    public OrderController(OrderProducer orderProducer) {
        this.orderProducer = orderProducer;
    }

    @PostMapping
    public String placeOrder(@RequestBody PlaceOrderRequest request) {
        Order order = new Order(
                UUID.randomUUID().toString(),
                request.userId(),
                request.type(),
                request.price(),
                request.quantity(),
                System.currentTimeMillis()
        );


        orderProducer.sendOrder(order);

        return "Order Received & Queued: " + order.getId();
    }
}

record PlaceOrderRequest(
        String userId,
        BigDecimal price,
        BigDecimal quantity,
        Order.Type type
) {}