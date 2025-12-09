package com.nextrade.controller;

import com.nextrade.repository.TradeRepository;
import com.nextrade.repository.entity.TradeEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/trades")
public class TradeController {

    private final TradeRepository tradeRepository;

    public TradeController(TradeRepository tradeRepository) {
        this.tradeRepository = tradeRepository;
    }


    @GetMapping
    public List<TradeEntity> getAllTrades() {
        return tradeRepository.findAll();
    }
}