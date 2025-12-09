package com.nextrade.engine.model;

import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@NoArgsConstructor
public class Order {
    public enum Type { BUY, SELL }

    private String id;       // Emri takip etmek için unique ID
    private String userId;
    private Type type;
    private BigDecimal price;
    private BigDecimal quantity;
    private long timestamp;  // Epoch time (milisaniye)

    public Order(String id, String userId, Type type, BigDecimal price, BigDecimal quantity, long timestamp) {
        this.id = id;
        this.userId = userId;
        this.type = type;
        this.price = price;
        this.quantity = quantity;
        this.timestamp = timestamp;
    }

    // Getter ve Setter'lar
    public BigDecimal getPrice() { return price; }
    public BigDecimal getQuantity() { return quantity; }
    public void setQuantity(BigDecimal quantity) { this.quantity = quantity; }
    public Type getType() { return type; }
    public String getUserId() { return userId; }
    public long getTimestamp() { return timestamp; }
    public String getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Order{id='" + id + "', price=" + price + ", qty=" + quantity + "}";
    }
}