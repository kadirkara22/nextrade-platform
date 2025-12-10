package com.nextrade.service;

import com.nextrade.engine.core.OrderBook;
import com.nextrade.engine.core.TradeListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import com.nextrade.engine.model.Order;
import com.nextrade.engine.model.Trade;
import com.nextrade.repository.TradeRepository;
import com.nextrade.repository.entity.TradeEntity;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;

@Service
public class OrderMatchingService implements TradeListener {

    private final OrderBook orderBook;
    private final TradeRepository tradeRepository;
    private final SimpMessagingTemplate messagingTemplate;

    public OrderMatchingService(TradeRepository tradeRepository, SimpMessagingTemplate messagingTemplate) {
        this.tradeRepository = tradeRepository;
        this.messagingTemplate = messagingTemplate;
        this.orderBook = new OrderBook(this);
    }
    public void placeOrder(Order order) {
        System.out.println("📨 New Order Received: " + order.getId());
        orderBook.processOrder(order);
    }


    @Override
    public void onTrade(Trade trade) {
        System.out.println("⚡ TRADE EXECUTED: " + trade);


        TradeEntity entity = new TradeEntity();
        entity.setBuyOrderId(trade.buyOrderId());
        entity.setSellOrderId(trade.sellOrderId());
        entity.setPrice(trade.price());
        entity.setQuantity(trade.quantity());


        entity.setTransactionTime(
                LocalDateTime.ofInstant(Instant.ofEpochMilli(trade.timestamp()), ZoneId.systemDefault())
        );


        tradeRepository.save(entity);
        System.out.println("💾 Saved to DB: Trade ID " + entity.getId());

        messagingTemplate.convertAndSend("/topic/trades", trade);
    }
}