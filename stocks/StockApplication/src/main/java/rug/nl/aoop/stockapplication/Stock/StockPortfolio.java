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

    /**
     * isEmpty method.
     * @return empty
     */
    public boolean isEmpty() {
        for(Map.Entry<String, Object> entry : ownedShares.entrySet()){
            if((int)entry.getValue() > 0){
                return false;
            }
        }
        return true;
    }

    /**
     * hasStockmethod.
     * @param stock stock
     * @return has
     */
    public boolean haveStock(String stock){
        return ownedShares.containsKey(stock);
    }
}
