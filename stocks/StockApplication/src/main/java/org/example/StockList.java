package org.example;

import java.util.HashMap;
import java.util.Map;

/**
 * StockList class.
 */
public class StockList {
    private Map<String, Stock> stocks; // This will hold your stocks keyed by their symbols

    /**
     * constructor method.
     */
    // No-args constructor
    public StockList() {
        stocks = new HashMap<>();
    }

    // Getter and setter

    /**
     * getStocks method.
     * @return map of stocks
     */
    public Map<String, Stock> getStocks() {
        return stocks;
    }

    /**
     * setStoks method.
     * @param stocks stocks
     */
    public void setStocks(Map<String, Stock> stocks) {
        this.stocks = stocks;
    }
}

