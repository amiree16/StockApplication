package rug.nl.aoop.stockapplication.StockCommands;

import nl.rug.aoop.command.Command;
import nl.rug.aoop.networking.Server.Server;
import rug.nl.aoop.stockapplication.Stock.StockExchange;

/**
 * AbstractStockCommand class.
 */
public abstract class AbstractStockCommand implements Command {
    /**
     * stock exchange.
     */
    protected StockExchange stockExchange;
    /**
     * Server.
     */
    protected Server server;

    /**
     * constructor method.
     * @param stockExchange stockExchange
     * @param server server
     */

    public AbstractStockCommand(StockExchange stockExchange, Server server){
        this.stockExchange = stockExchange;
        this.server = server;
    }
}
