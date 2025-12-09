package com.nextrade.engine.model;

import java.math.BigDecimal;

public record Trade(
        String buyOrderId,  // Alan emrin ID'si
        String sellOrderId, // Satan emrin ID'si
        BigDecimal price,   // İşlemin gerçekleştiği fiyat
        BigDecimal quantity,// İşlem miktarı
        long timestamp      // İşlem zamanı
) {}