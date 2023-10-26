package rug.nl.aoop.stockapplication.StockCommands;

import rug.nl.aoop.stockapplication.Stock.Stock;
import rug.nl.aoop.stockapplication.Stock.StockExchange;
import rug.nl.aoop.stockapplication.Trader;
import java.util.List;
import java.util.Map;

/**
 * BuyStock class.
 */
public class BuyStock extends AbstractStockCommand {
    /**
     * constructor method.
     * @param stockExchange stockExchange
     */
    public BuyStock(StockExchange stockExchange) {
        super(stockExchange);
    }

    /**
     * execute command method.
     * @param params params
     */
    @Override
    public void execute(Map<String, Object> params) {
        System.out.println("BUY COMMAND EXECUTING");
        String symbol = (String) params.get("symbol");
        double amount = (double) params.get("amount");
        double price = (double) params.get("price");
        int id = (int) params.get("id");

        for(Stock stock : stockExchange.getListOfStocks()){ // update stockList
            if(stock.getSymbol().equals(symbol)){
                stock.setInitialPrice(price);
                stock.setSharesOutstanding((long)(stock.getSharesOutstanding() + amount));
                break;
            }
        }

        for(Trader trader : stockExchange.getListOfTraders()){ // update traderList
            if(stockExchange.getListOfTraders().indexOf(trader) == id){
                if(trader.getStockPortfolio().getOwnedShares().containsKey(symbol)){
                    int previous = (int) trader.getStockPortfolio().getOwnedShares().get(symbol);
                    trader.getStockPortfolio().getOwnedShares().put(symbol, previous + amount);
                }else{
                    trader.getStockPortfolio().getOwnedShares().put(symbol, amount);
                }
                break;
            }
        }

    }
}