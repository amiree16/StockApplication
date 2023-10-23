package org.example.StockCommands;

import org.example.Stock;
import org.example.StockList;

import java.util.Map;

/**
 * BuyStock class.
 */
public class BuyStock extends AbstractStockCommand {
    /**
     * Constructor method.
     */
    public BuyStock(StockList stockList){
        super(stockList);
    }

    /**
     * execute command method.
     * @param params params
     */
    @Override
    public void execute(Map<String, Object> params) {

    }
}
