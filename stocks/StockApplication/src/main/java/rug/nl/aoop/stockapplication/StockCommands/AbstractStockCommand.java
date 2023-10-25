package rug.nl.aoop.stockapplication.StockCommands;

import nl.rug.aoop.command.Command;
import rug.nl.aoop.stockapplication.Stock;
import rug.nl.aoop.stockapplication.Trader;

import java.util.List;

/**
 * AbstractStockCommand class.
 */
public abstract class AbstractStockCommand implements Command {
    protected List<Trader> traderList;
    protected List<Stock> stockList;
    /**
     * Constructor method.
     */
    public AbstractStockCommand(List<Trader> traderList, List<Stock> stockList){
        this.traderList = traderList;
        this.stockList = stockList;
    }
}
