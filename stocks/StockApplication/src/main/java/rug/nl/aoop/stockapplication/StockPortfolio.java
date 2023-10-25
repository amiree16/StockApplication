package rug.nl.aoop.stockapplication;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;

import java.util.HashMap;
import java.util.Map;

/**
 * StockPortfolio class.
 */
@Getter
public class StockPortfolio {
    @JsonProperty("ownedShares")
    private Map<String, Double> ownedShares;

    /**
     * contructor method.
     */
    public StockPortfolio(){
        ownedShares = new HashMap<>();
    }

    public void setOwnedShares(Map<String, Double> ownedShares) {
        this.ownedShares = ownedShares;
    }

}
