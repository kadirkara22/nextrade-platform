package com.nextrade.engine;

import com.nextrade.engine.core.OrderBook;
import com.nextrade.engine.model.Order;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        // HATA BURADAYDI: Parametresiz çağırıyordun.
        // DÜZELTME: Basit bir Listener veriyoruz. "Trade olunca ekrana yaz" diyoruz.
        OrderBook book = new OrderBook(trade -> {
            System.out.println("⚡ TRADE EVENT: " + trade);
        });

        // 1. Satıcı A: 50.000$'dan 1 BTC satıyor
        book.processOrder(new Order("1", "UserA", Order.Type.SELL,
                new BigDecimal("50000"), new BigDecimal("1"), 1000L));

        // 2. Satıcı B: 51.000$'dan 2 BTC satıyor
        book.processOrder(new Order("2", "UserB", Order.Type.SELL,
                new BigDecimal("51000"), new BigDecimal("2"), 1001L));

        System.out.println("\n--- Alıcı C Geliyor ---");
        // 3. Alıcı C: 52.000$'dan 2 BTC almak istiyor
        book.processOrder(new Order("3", "UserC", Order.Type.BUY,
                new BigDecimal("52000"), new BigDecimal("2"), 1002L));
    }
}