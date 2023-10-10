package nl.rug.aoop.networking.Client;

import nl.rug.aoop.messagequeue.Message;
import nl.rug.aoop.networking.Server.HandlingIncomingMessages;
import nl.rug.aoop.command.CommandHandler;

import java.util.Map;

import static nl.rug.aoop.messagequeue.Message.fromJson;

public class HandleCommand implements MessageHandler {
    private CommandHandler commandHandler;

    public HandleCommand(CommandHandler commandHandler) {
        this.commandHandler = commandHandler;
    }

    @Override
    public void handleMessage(String message, HandlingIncomingMessages handle) {
        Message message1 = fromJson(message);
        commandHandler.execute(message1.getHeader(), new Map<String message1.getHeader(), Object>() {
        });
    }
}
