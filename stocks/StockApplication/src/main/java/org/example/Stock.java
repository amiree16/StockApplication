package org.example; // Change this to your actual package name

import nl.rug.aoop.model.StockDataModel;

import java.math.BigDecimal;

public class Stock implements StockDataModel {
    private String symbol;
    private String name;
    private long sharesOutstanding;
    private double initialPrice;
    private int index;

    // No-args constructor
    public Stock() {
    }

    // Getters and setters


    public int getIndex() {
        return index;
    }

    public String getSymbol() {
        return symbol;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getSharesOutstanding() {
        return sharesOutstanding;
    }

    @Override
    public double getMarketCap() {
        return sharesOutstanding*initialPrice;
    }

    @Override
    public double getPrice() {
        return initialPrice;
    }

    public void setSharesOutstanding(long sharesOutstanding) {
        this.sharesOutstanding = sharesOutstanding;
    }

    public double getInitialPrice() {
        return initialPrice;
    }

    public void setInitialPrice(Double initialPrice) {
        this.initialPrice = initialPrice;
    }
}
