package rug.nl.aoop.stockapplication.StockCommands;

import rug.nl.aoop.stockapplication.Stock.Stock;
import rug.nl.aoop.stockapplication.Trader;

import java.util.List;
import java.util.Map;

/**
 * Sell Stock class.
 */
public class SellStock extends AbstractStockCommand{
    /**
     * constructor method.
     * @param traderList traderlist
     * @param stockList stocklist
     */
    public SellStock(List<Trader> traderList, List<Stock> stockList){
        super(traderList, stockList);
    }

    /**
     * execute command method.
     * @param params params
     */
    @Override
    public void execute(Map<String, Object> params) {
        System.out.println("SELL COMMAND EXECUTING");
        String head = (String)   params.get("command");
        String symbol = (String) params.get("symbol");
        double amount = (double) params.get("amount");
        double price = (double) params.get("price");
        int id = (int) params.get("id");
    }
}
