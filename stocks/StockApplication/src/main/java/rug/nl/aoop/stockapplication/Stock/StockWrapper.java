package rug.nl.aoop.stockapplication.Stock;

import java.util.Map;

/**
 * StockWrapper class.
 */
public class StockWrapper {
    private Map<String, Stock> stocks;

    // Standard getters and setters

    public Map<String, Stock> getStocks() {
        return stocks;
    }

    public void setStocks(Map<String, Stock> stocks) {
        this.stocks = stocks;
    }

    // ... (other methods like toString, if necessary)
}