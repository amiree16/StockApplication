package rug.nl.aoop.stockapplication.StockCommands;

import rug.nl.aoop.stockapplication.Stock;
import rug.nl.aoop.stockapplication.Trader;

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
    public SellStock(List <Trader> traderList){
        super(traderList);
    }

    /**
     * execute command method.
     * @param params params
     */
    @Override
    public void execute(Map<String, Object> params) {
        String stock = (String) params.get("stock");
        double amount = (double) params.get("amount");
        String trader = (String) params.get("trader");

        // execute
        for(Trader who : traderList){
            if(trader.equals(who.getName())){
                for(Stock what : who.getListOfStocks()){
                    if(stock.equals(what.getName())){
                        // execute
                    }
                }
            }
        }
    }
}
