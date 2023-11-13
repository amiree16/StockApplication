package nl.rug.aoop.command;

/**
 * interface for command handler factories.
 */
public interface AbstractCommandHandlerFactory {
    /**
     * method to add commands of a specific command handler to a command handler.
     * @return command handler
     */
    CommandHandler createCommandHandler();
}
