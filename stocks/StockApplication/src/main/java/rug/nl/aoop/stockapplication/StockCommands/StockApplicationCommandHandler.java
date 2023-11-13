package rug.nl.aoop.stockapplication.StockCommands;

import nl.rug.aoop.command.AbstractCommandHandlerFactory;
import nl.rug.aoop.command.CommandHandler;
import nl.rug.aoop.networking.Server.Server;
import rug.nl.aoop.stockapplication.Stock.StockExchange;

/**
 * StockApplicationCommandHandler class.
 */
public class StockApplicationCommandHandler implements AbstractCommandHandlerFactory {
    private StockExchange stockExchange;
    private Server server;

    /**
     * constructor method.
     * @param stockExchange stockExchange
     * @param server server
     */
    public StockApplicationCommandHandler(StockExchange stockExchange, Server server){
        this.stockExchange = stockExchange;
        this.server = server;
    }

    @Override
    public CommandHandler createCommandHandler() {
        CommandHandler commandHandler = new CommandHandler();
        commandHandler.registerCommand("Buy", new BuyStock(stockExchange, server));
        commandHandler.registerCommand("Sell", new SellStock(stockExchange, server));
        return commandHandler;
    }
}
