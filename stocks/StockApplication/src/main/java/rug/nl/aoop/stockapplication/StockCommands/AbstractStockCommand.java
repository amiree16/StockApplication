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
    /**
     * Constructor method.
     */
    public AbstractStockCommand(List<Trader> traderList){
        this.traderList = traderList;
    }
}
