package rug.nl.aoop.stockapplication.StockCommands;

import rug.nl.aoop.stockapplication.Stock;

import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Sell Stock class.
 */
public class SellStock extends AbstractStockCommand{
    /**
     * Constructor method.
     */
    public SellStock(List<Stock> stocks){
        super(stocks);
    }

    /**
     * execute command method.
     * @param params params
     */
    @Override
    public void execute(Map<String, Object> params) {
        String stock = (String) params.get("stock");
        Integer amount = (Integer) params.get("amount");

        // execute
        for(Stock object : stockList){
            if(stock.equals(object.getName())){
                // execute command

                return;
            }
        }
    }
}
