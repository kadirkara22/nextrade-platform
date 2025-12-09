package com.nextrade.engine.core;

import com.nextrade.engine.model.Order;
import com.nextrade.engine.model.Trade;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class OrderBookTest {

    private OrderBook orderBook;
    private List<Trade> trades; // Oluşan trade'leri burada toplayacağız

    @BeforeEach
    void setUp() {
        trades = new ArrayList<>();

        // Lambda Expression ile basit bir listener yazıyoruz
        // "Her trade olduğunda, trades listesine ekle" diyoruz.
        orderBook = new OrderBook(trade -> trades.add(trade));
    }

    @Test
    void shouldMatchFullOrderAndGenerateTradeEvent() {
        Order sellOrder = new Order("1", "Seller", Order.Type.SELL,
                new BigDecimal("50000"), new BigDecimal("1"), System.currentTimeMillis());

        Order buyOrder = new Order("2", "Buyer", Order.Type.BUY,
                new BigDecimal("50000"), new BigDecimal("1"), System.currentTimeMillis());

        orderBook.processOrder(sellOrder);
        orderBook.processOrder(buyOrder);

        // 1. Miktarlar sıfırlandı mı?
        assertThat(sellOrder.getQuantity()).isEqualByComparingTo("0");
        assertThat(buyOrder.getQuantity()).isEqualByComparingTo("0");

        // 2. YENİ: Trade eventi oluştu mu?
        assertThat(trades).hasSize(1); // 1 işlem olmalı

        Trade trade = trades.get(0);
        assertThat(trade.price()).isEqualByComparingTo("50000");
        assertThat(trade.quantity()).isEqualByComparingTo("1");
        assertThat(trade.buyOrderId()).isEqualTo("2"); // Buyer ID
        assertThat(trade.sellOrderId()).isEqualTo("1"); // Seller ID
    }

    // Diğer test metodları (shouldMatchPartially vb.) aynı kalabilir,
    // sadece logic test ettiğimiz için hata vermezler, setUp() onları kurtarır.
}