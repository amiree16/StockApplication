package rug.nl.aoop.stockapplication.StockCommands;

import nl.rug.aoop.command.AbstractCommandHandlerFactory;
import nl.rug.aoop.command.CommandHandler;
import rug.nl.aoop.stockapplication.Stock;
import rug.nl.aoop.stockapplication.Trader;

import java.util.List;

/**
 * StockApplicationCommandHandler class.
 */
public class StockApplicationCommandHandler implements AbstractCommandHandlerFactory {
    private List<Trader> traderList;
    /**
     * Constructor method.
     */
    public StockApplicationCommandHandler(List<Trader> traderList){
        this.traderList = traderList;
    }

    @Override
    public CommandHandler createCommandHandler() {
        CommandHandler commandHandler = new CommandHandler();
        commandHandler.registerCommand("Buy", new BuyStock(traderList));
        commandHandler.registerCommand("Sell", new SellStock(traderList));
        return commandHandler;
    }
}
