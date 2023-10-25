package rug.nl.aoop.stockapplication.Stock;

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
    private Map<String, Object> ownedShares;

    /**
     * contructor method.
     */
    public StockPortfolio(){
        ownedShares = new HashMap<>();
    }

    public void setOwnedShares(Map<String, Object> ownedShares) {
        this.ownedShares = ownedShares;
    }

    public boolean isEmpty() {
        for(Map.Entry<String, Object> entry : ownedShares.entrySet()){
            if((double)entry.getValue() > 0){
                return false;
            }
        }
        return true;
    }

    public boolean haveStock(String stock){
        return ownedShares.containsKey(stock);
    }

    public double haveToSell(String stock){
        return (double)ownedShares.get(stock);
    }
}
