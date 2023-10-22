package org.example.StockCommands;

import nl.rug.aoop.command.AbstractCommandHandlerFactory;
import nl.rug.aoop.command.CommandHandler;

/**
 * StockApplicationCommandHandler class.
 */
public class StockApplicationCommandHandler implements AbstractCommandHandlerFactory {
    /**
     * Constructor method.
     */
    public StockApplicationCommandHandler(){

    }

    @Override
    public CommandHandler createCommandHandler() {
        CommandHandler commandHandler = new CommandHandler();
        commandHandler.registerCommand("Buy", new BuyStock());
        return commandHandler;
    }
}
