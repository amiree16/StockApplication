package nl.rug.aoop.networking.Client;

import nl.rug.aoop.messagequeue.MessageQueue.Message;
import nl.rug.aoop.networking.Server.Communicator;
import nl.rug.aoop.command.CommandHandler;

import static nl.rug.aoop.messagequeue.MessageQueue.Message.fromJson;

public class HandleCommand implements MessageHandler {
    private CommandHandler commandHandler;

    public HandleCommand(CommandHandler commandHandler) {
        this.commandHandler = commandHandler;
    }

    @Override
    public void handleMessage(String message, Communicator handle) {
        Message message1 = fromJson(message);
        commandHandler.execute(message1.getHeader());
    }
}
