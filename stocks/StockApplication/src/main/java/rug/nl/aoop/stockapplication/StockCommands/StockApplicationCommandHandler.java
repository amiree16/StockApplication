package rug.nl.aoop.stockapplication.StockCommands;

import nl.rug.aoop.command.AbstractCommandHandlerFactory;
import nl.rug.aoop.command.CommandHandler;
import rug.nl.aoop.stockapplication.Stock.Stock;
import rug.nl.aoop.stockapplication.Stock.StockExchange;
import rug.nl.aoop.stockapplication.Trader;

import java.util.List;

/**
 * StockApplicationCommandHandler class.
 */
public class StockApplicationCommandHandler implements AbstractCommandHandlerFactory {
    private StockExchange stockExchange;

    /**
     * constructor method.
     * @param stockExchange stockExchange
     */
    public StockApplicationCommandHandler(StockExchange stockExchange){
        this.stockExchange = stockExchange;
    }

    @Override
    public CommandHandler createCommandHandler() {
        CommandHandler commandHandler = new CommandHandler();
        commandHandler.registerCommand("Buy", new BuyStock(stockExchange));
        commandHandler.registerCommand("Sell", new SellStock(stockExchange));
        return commandHandler;
    }
}
