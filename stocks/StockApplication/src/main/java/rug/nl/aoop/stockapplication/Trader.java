package rug.nl.aoop.stockapplication;

import lombok.Getter;
import nl.rug.aoop.model.TraderDataModel;
import rug.nl.aoop.stockapplication.Stock.Stock;
import rug.nl.aoop.stockapplication.Stock.StockPortfolio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * Trader class.
 */
@Getter
public class Trader implements TraderDataModel {
    private String id;
    private String name;
    private double funds;
    private StockPortfolio stockPortfolio;
    private List<Stock> listOfStocks;

    /**
     * Constructor method.
     */

    public Trader() {
    }

    /**
     * setStockPortfolio method.
     * @param stockPortfolio stockPortfolio
     */
    public void setStockPortfolio(StockPortfolio stockPortfolio) {
        this.stockPortfolio = stockPortfolio;
    }

    // Getters and setters

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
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

    public void setListOfStocks(List<Stock> listOfStocks) {
        this.listOfStocks = listOfStocks;
    }

    /**
     * tradeOp method.
     * @param stock stock
     * @param amount amount
     * @param sell sell
     */
    public void tradeOp(String stock, double amount, boolean sell) {
        if (sell) {
            for (Stock what : listOfStocks) {
                if (stock.equals(what.getName())) { // change stock nº
                    Map<String, Double> ownedShares = stockPortfolio.getOwnedShares();
                    if (ownedShares.containsKey(what.getName())) { // update
                        double amountAfterTradeInTrader = ownedShares.get(what.getName()) - amount;
                        // change amount of stock
                        ownedShares.put(what.getName(), amountAfterTradeInTrader);
                    } else { // add stocks
                        double amountAfterTrade = 0; // change price of stock
                        ownedShares.put(what.getName(), amountAfterTrade);
                    }
                }
            }
        }
    }
}
