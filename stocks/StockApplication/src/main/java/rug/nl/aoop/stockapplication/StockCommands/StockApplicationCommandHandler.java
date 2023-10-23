package rug.nl.aoop.stockapplication.StockCommands;

import nl.rug.aoop.command.AbstractCommandHandlerFactory;
import nl.rug.aoop.command.CommandHandler;
import rug.nl.aoop.stockapplication.Stock;

import java.util.List;

/**
 * StockApplicationCommandHandler class.
 */
public class StockApplicationCommandHandler implements AbstractCommandHandlerFactory {
    private List<Stock> stockList;
    /**
     * Constructor method.
     */
    public StockApplicationCommandHandler(List<Stock> stockList){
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
