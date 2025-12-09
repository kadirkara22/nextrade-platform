package com.nextrade.engine.core;

import com.nextrade.engine.model.Trade;

public interface TradeListener {
    // Eşleşme olduğunda bu metod tetiklenecek
    void onTrade(Trade trade);
}