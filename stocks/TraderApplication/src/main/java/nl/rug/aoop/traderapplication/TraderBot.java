package nl.rug.aoop.traderapplication;

import rug.nl.aoop.stockapplication.Stock;
import rug.nl.aoop.stockapplication.StockPortfolio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TraderBot{
    private String id;
    private String name;
    private double funds;
    private StockPortfolio stockPortfolio;
    private List<Stock> listOfStocks;
    public TraderBot() {
    }

    /**
     * getStockPortfolio method.
     * @return stockPortfolio
     */
    public StockPortfolio getStockPortfolio() {
        return stockPortfolio;
    }

    /**
     * setStockPortfolio method.
     * @param stockPortfolio stockPortfolio
     */
    public void setStockPortfolio(StockPortfolio stockPortfolio) {
        this.stockPortfolio = stockPortfolio;
    }

    // Getters and setters

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getFunds() {
        return funds;
    }

    public List<String> getOwnedStocks() {
        if (stockPortfolio != null && stockPortfolio.getOwnedShares() != null) {
            return new ArrayList<>(stockPortfolio.getOwnedShares().keySet());
        }
        return Collections.emptyList();
    }

    public void setFunds(double funds) {
        this.funds = funds;
    }
}
