package org.example.StockCommands;

import org.example.Stock;

import java.util.List;
import java.util.Map;

/**
 * Sell Stock class.
 */
public class SellStock extends AbstractStockCommand{
    /**
     * Constructor method.
     */
    public SellStock(List<Stock> stock){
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
