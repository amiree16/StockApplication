package nl.rug.aoop.networking.Client;

import nl.rug.aoop.messagequeue.MessageQueue.Message;
import nl.rug.aoop.networking.Server.Communicator;
import nl.rug.aoop.command.CommandHandler;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import static nl.rug.aoop.messagequeue.MessageQueue.Message.fromJson;

public class HandleCommand implements MessageHandler {
    private CommandHandler commandHandler;

    public HandleCommand(CommandHandler commandHandler) {
        this.commandHandler = commandHandler;
    }

    @Override
    public void handleMessage(String message, Communicator communicator) {
        Message message1 = fromJson(message);

        Map<String, Object> params= new HashMap<>();
        params.put("header", message1.getHeader());
        params.put("body", message1.getBody());
        params.put("response", communicator);

        commandHandler.handleCommand(message1.getHeader(), params);
    }
}
