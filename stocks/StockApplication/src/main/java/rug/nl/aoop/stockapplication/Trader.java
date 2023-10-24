package rug.nl.aoop.stockapplication;

import nl.rug.aoop.model.TraderDataModel;
import rug.nl.aoop.stockapplication.Stock;
import rug.nl.aoop.stockapplication.StockPortfolio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * Trader class.
 */
public class Trader implements TraderDataModel {
    private String id;
    private String name;
    private double funds;
    private StockPortfolio stockPortfolio;
    private List<Stock> listOfStocks;
    private Map<String, Integer> stockData;
    /**
     * Constructor method.
     */
    public Trader() {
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

    // Overriding the getOwnedStocks method
    @Override
    public List<String> getOwnedStocks() {
        if (stockPortfolio != null && stockPortfolio.getOwnedShares() != null) {
            return new ArrayList<>(stockPortfolio.getOwnedShares().keySet());
        }
        return Collections.emptyList();
    }

    public void setFunds(double funds) {
        this.funds = funds;
    }

    // Other methods like 'buyStock', 'sellStock' could be implemented here depending on your logic

    @Override
    public String toString() {
        return "Trader{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", funds=" + funds +
                ", stockPortfolio=" + stockPortfolio +
                '}';
    }

    public List<Stock> getListOfStocks() {
        return listOfStocks;
    }

    public void setListOfStocks(List<Stock> listOfStocks) {
        this.listOfStocks = listOfStocks;
    }

    public void makeStockData(){
        for(Stock stock : listOfStocks){

        }
    }
}
