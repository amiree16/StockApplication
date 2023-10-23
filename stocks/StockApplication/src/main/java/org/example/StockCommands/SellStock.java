package org.example.StockCommands;

import org.example.Stock;
import org.example.StockList;

import java.util.Map;

/**
 * Sell Stock class.
 */
public class SellStock extends AbstractStockCommand{
    /**
     * Constructor method.
     */
    public SellStock(StockList stock){
        super(stock);
    }

    /**
     * execute command method.
     * @param params params
     */
    @Override
    public void execute(Map<String, Object> params) {

    }
}
