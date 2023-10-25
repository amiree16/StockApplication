package rug.nl.aoop.stockapplication.Stock; // Change this to your actual package name

import nl.rug.aoop.model.StockDataModel;

/**
 * Stock class.
 */
public class Stock implements StockDataModel {
    private String symbol;
    private String name;
    private long sharesOutstanding;
    private double price;
    private int index;

    /**
     * constructor method.
     */
    public Stock() {
    }

    // Getters and setters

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
        return sharesOutstanding*price;
    }

    @Override
    public double getPrice() {
        return price;
    }

    public void setSharesOutstanding(long sharesOutstanding) {
        this.sharesOutstanding = sharesOutstanding;
    }

    public double getInitialPrice() {
        return price;
    }

    public void setInitialPrice(Double initialPrice) {
        this.price = initialPrice;
    }
}
