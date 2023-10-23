package org.example.StockCommands;

import org.example.Stock;

import java.util.List;
import java.util.Map;

/**
 * BuyStock class.
 */
public class BuyStock extends AbstractStockCommand {
    /**
     * Constructor method.
     */
    public BuyStock(List<Stock> stockList){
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
