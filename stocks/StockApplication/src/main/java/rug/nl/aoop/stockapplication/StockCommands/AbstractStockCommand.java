package rug.nl.aoop.stockapplication.StockCommands;

import nl.rug.aoop.command.Command;
import rug.nl.aoop.stockapplication.Stock;

import java.util.List;

/**
 * AbstractStockCommand class.
 */
public abstract class AbstractStockCommand implements Command {
    protected List<Stock> stockList;
    /**
     * Constructor method.
     */
    public AbstractStockCommand(List<Stock> stockList){
        this.stockList = stockList;
    }
}
