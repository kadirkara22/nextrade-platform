package com.nextrade.engine.core;

import com.nextrade.engine.model.Order;
import com.nextrade.engine.model.Trade;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.PriorityQueue;

public class OrderBook {

    private final TradeListener tradeListener;

    public OrderBook(TradeListener tradeListener) {
        this.tradeListener = tradeListener;
    }

    // BUY: En Yüksek Fiyat Tepede. Fiyatlar Eşitse -> En Eski Zaman Tepede
    private final PriorityQueue<Order> buyOrders = new PriorityQueue<>(
            Comparator.comparing(Order::getPrice).reversed()
                    .thenComparing(Order::getTimestamp)
    );

    // SELL: En Düşük Fiyat Tepede. Fiyatlar Eşitse -> En Eski Zaman Tepede
    private final PriorityQueue<Order> sellOrders = new PriorityQueue<>(
            Comparator.comparing(Order::getPrice)
                    .thenComparing(Order::getTimestamp)
    );

    public void processOrder(Order order) {
        if (order.getType() == Order.Type.BUY) {
            matchOrder(order, sellOrders, buyOrders); // Buy emri Sell kuyruğu ile eşleşir
        } else {
            matchOrder(order, buyOrders, sellOrders); // Sell emri Buy kuyruğu ile eşleşir
        }
    }

    // Kod tekrarını önlemek için Generic metod yazdım
    private void matchOrder(Order incomingOrder, PriorityQueue<Order> oppositeBook, PriorityQueue<Order> sameSideBook) {

        // Karşı tarafta emir var mı VE Gelen emir bitmedi mi?
        while (!oppositeBook.isEmpty() && incomingOrder.getQuantity().compareTo(BigDecimal.ZERO) > 0) {

            Order bestMatch = oppositeBook.peek();

            // Fiyat kontrolü
            boolean isMatchPossible;
            if (incomingOrder.getType() == Order.Type.BUY) {
                // Alış fiyatı >= Satış fiyatı olmalı
                isMatchPossible = incomingOrder.getPrice().compareTo(bestMatch.getPrice()) >= 0;
            } else {
                // Satış fiyatı <= Alış fiyatı olmalı
                isMatchPossible = incomingOrder.getPrice().compareTo(bestMatch.getPrice()) <= 0;
            }

            if (!isMatchPossible) {
                break; // Fiyatlar uyuşmuyor, döngüyü kır
            }

            // İşlem yapılacak miktar (Min olanı al)
            BigDecimal tradedQty = incomingOrder.getQuantity().min(bestMatch.getQuantity());

            Trade trade = new Trade(
                    incomingOrder.getType() == Order.Type.BUY ? incomingOrder.getId() : bestMatch.getId(), // Buy ID
                    incomingOrder.getType() == Order.Type.SELL ? incomingOrder.getId() : bestMatch.getId(), // Sell ID
                    bestMatch.getPrice(), // Fiyat her zaman defterde bekleyen emrin fiyatıdır!
                    tradedQty,
                    System.currentTimeMillis()
            );

            // Dinleyiciye haber veriyoruz (Console yerine buraya gidiyor)
            tradeListener.onTrade(trade);

            // Miktarları düş
            incomingOrder.setQuantity(incomingOrder.getQuantity().subtract(tradedQty));
            bestMatch.setQuantity(bestMatch.getQuantity().subtract(tradedQty));

            // Karşıdaki emir bittiyse kuyruktan at
            if (bestMatch.getQuantity().compareTo(BigDecimal.ZERO) == 0) {
                oppositeBook.poll();
            }
        }

        // Eğer hala miktar kaldıysa, emri kendi defterine ekle
        if (incomingOrder.getQuantity().compareTo(BigDecimal.ZERO) > 0) {
            sameSideBook.add(incomingOrder);
            System.out.println("➕ ADDED to OrderBook: " + incomingOrder);
        }
    }
}