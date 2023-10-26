package rug.nl.aoop.stockapplication.StockCommands;

import nl.rug.aoop.command.Command;
import nl.rug.aoop.networking.Server.Server;
import rug.nl.aoop.stockapplication.Stock.Stock;
import rug.nl.aoop.stockapplication.Stock.StockExchange;
import rug.nl.aoop.stockapplication.Trader;

import java.util.List;

/**
 * AbstractStockCommand class.
 */
public abstract class AbstractStockCommand implements Command {
    /**
     * stock exchange.
     */
    protected StockExchange stockExchange;
    /**
     * Server
     */
    protected Server server;

    /**
     * constructor method.
     * @param stockExchange stockExchange
     */

    public AbstractStockCommand(StockExchange stockExchange, Server server){
        this.stockExchange = stockExchange;
        this.server = server;
    }
}
