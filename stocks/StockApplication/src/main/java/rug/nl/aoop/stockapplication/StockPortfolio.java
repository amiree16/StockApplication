package rug.nl.aoop.stockapplication;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.HashMap;
import java.util.Map;

/**
 * StockPortfolio class.
 */
public class StockPortfolio {
    @JsonProperty("ownedShares")
    private Map<String, Integer> ownedShares;

    public StockPortfolio(){
        ownedShares = new HashMap<>();
    }

    public Map<String, Integer> getOwnedShares() {
        return ownedShares;
    }

    public void setOwnedShares(Map<String, Integer> ownedShares) {
        this.ownedShares = ownedShares;
    }
}
