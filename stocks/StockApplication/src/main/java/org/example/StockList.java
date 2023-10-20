package org.example;
import java.util.Map;

    public class StockList {
        private Map<String, Stock> stocks; // This will hold your stocks keyed by their symbols

        // No-args constructor
        public StockList() {
        }

        // Getter and setter

        public Map<String, Stock> getStocks() {
            return stocks;
        }

        public void setStocks(Map<String, Stock> stocks) {
            this.stocks = stocks;
        }
    }

