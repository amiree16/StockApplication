package org.example.StockCommands;

import nl.rug.aoop.command.Command;
import org.example.Stock;
import org.example.StockList;

/**
 * AbstractStockCommand class.
 */
public abstract class AbstractStockCommand implements Command {
    private StockList stockList;
    /**
     * Constructor method.
     */
    public AbstractStockCommand(StockList stockList){
        this.stockList = stockList;
    }
}
