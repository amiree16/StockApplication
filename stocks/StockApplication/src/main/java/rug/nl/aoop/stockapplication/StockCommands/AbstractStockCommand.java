package rug.nl.aoop.stockapplication.StockCommands;

import nl.rug.aoop.command.Command;
import rug.nl.aoop.stockapplication.Stock.Stock;
import rug.nl.aoop.stockapplication.Trader;

import java.util.List;

/**
 * AbstractStockCommand class.
 */
public abstract class AbstractStockCommand implements Command {
    /**
     * list of traders.
     */
    protected List<Trader> traderList;
    /**
     * list of stocks.
     */
    protected List<Stock> stockList;

    /**
     * constructor method.
     * @param traderList traderList
     * @param stockList stockList
     */

    public AbstractStockCommand(List<Trader> traderList, List<Stock> stockList){
        this.traderList = traderList;
        this.stockList = stockList;
    }
}
