package rug.nl.aoop.stockapplication.StockCommands;

import nl.rug.aoop.command.Command;
import rug.nl.aoop.stockapplication.Stock.Stock;
import rug.nl.aoop.stockapplication.Stock.StockExchange;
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
    protected StockExchange stockExchange;

    /**
     * constructor method.
     * @param stockExchange stockExchange
     */

    public AbstractStockCommand(StockExchange stockExchange){
        this.stockExchange = stockExchange;
    }
}
