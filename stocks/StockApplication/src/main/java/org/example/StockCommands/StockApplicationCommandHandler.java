package org.example.StockCommands;

import nl.rug.aoop.command.AbstractCommandHandlerFactory;
import nl.rug.aoop.command.CommandHandler;
import org.example.Stock;
import org.example.StockList;

/**
 * StockApplicationCommandHandler class.
 */
public class StockApplicationCommandHandler implements AbstractCommandHandlerFactory {
    private StockList stockList;
    /**
     * Constructor method.
     */
    public StockApplicationCommandHandler(StockList stockList){
        this.stockList = stockList;
    }

    @Override
    public CommandHandler createCommandHandler() {
        CommandHandler commandHandler = new CommandHandler();
        commandHandler.registerCommand("Buy", new BuyStock(stockList));
        commandHandler.registerCommand("Sell", new SellStock(stockList));
        return commandHandler;
    }
}
