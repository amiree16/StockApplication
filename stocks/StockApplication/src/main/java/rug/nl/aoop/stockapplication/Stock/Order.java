package rug.nl.aoop.stockapplication.Stock;

import lombok.Getter;

@Getter
public class Order {
    private String symbol;
    private double price;
    private double amount;
    private int traderId;

    public Order(String symbol, double price, double amount, int traderId){
        this.symbol = symbol;
        this.price = price;
        this.amount = amount;
        this.traderId = traderId;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
}
