package com.nextrade.controller;

import com.nextrade.repository.TradeRepository;
import com.nextrade.repository.entity.TradeEntity;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/trades")
public class TradeController {

    private final TradeRepository tradeRepository;

    public TradeController(TradeRepository tradeRepository) {
        this.tradeRepository = tradeRepository;
    }


    @GetMapping
    @Cacheable(value = "trades", key = "'allTrades'")
    @CircuitBreaker(name = "nextradeBreaker", fallbackMethod = "fallbackTrades")
    public List<TradeEntity> getAllTrades() {
        System.out.println("🐢 DB'den çekiliyor (Yavaş)...");

        try { Thread.sleep(1000); } catch (InterruptedException e) {}

        return tradeRepository.findAll();
    }

    public List<TradeEntity> fallbackTrades(Throwable t) {
        System.out.println("🚨 SİGORTA ATTI! Veritabanı cevap vermiyor: " + t.getMessage());

        return new ArrayList<>();
    }
}