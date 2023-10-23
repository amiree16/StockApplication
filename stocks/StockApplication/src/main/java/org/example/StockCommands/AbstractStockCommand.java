package org.example.StockCommands;

import nl.rug.aoop.command.Command;
import org.example.Stock;

import java.util.List;

/**
 * AbstractStockCommand class.
 */
public abstract class AbstractStockCommand implements Command {
    private List<Stock> stockList;
    /**
     * Constructor method.
     */
    public AbstractStockCommand(List<Stock> stockList){
        this.stockList = stockList;
    }
}
