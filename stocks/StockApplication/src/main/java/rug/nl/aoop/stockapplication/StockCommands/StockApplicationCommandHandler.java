package rug.nl.aoop.stockapplication.StockCommands;

import nl.rug.aoop.command.AbstractCommandHandlerFactory;
import nl.rug.aoop.command.CommandHandler;
import rug.nl.aoop.stockapplication.Stock.Stock;
import rug.nl.aoop.stockapplication.Trader;

import java.util.List;

/**
 * StockApplicationCommandHandler class.
 */
public class StockApplicationCommandHandler implements AbstractCommandHandlerFactory {
    private List<Trader> traderList;
    private List<Stock> stockList;

    /**
     * constructor method.
     * @param traderList traderList
     * @param stockList stockList
     */
    public StockApplicationCommandHandler(List<Trader> traderList, List<Stock> stockList){
        this.traderList = traderList;
        this.stockList = stockList;
    }

    @Override
    public CommandHandler createCommandHandler() {
        CommandHandler commandHandler = new CommandHandler();
        commandHandler.registerCommand("Buy", new BuyStock(traderList,stockList));
        commandHandler.registerCommand("Sell", new SellStock(traderList, stockList));
        return commandHandler;
    }
}
