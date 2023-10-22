package nl.rug.aoop.messagequeue;

import lombok.extern.slf4j.Slf4j;
import nl.rug.aoop.messagequeue.Message.Message;
import nl.rug.aoop.networking.Client.MessageHandler;
import nl.rug.aoop.networking.Server.Communicator;
import nl.rug.aoop.command.CommandHandler;

import java.util.HashMap;
import java.util.Map;

import static nl.rug.aoop.messagequeue.Message.Message.fromJson;

/**
 * Handle command class.
 */
@Slf4j
public class HandleCommand implements MessageHandler {
    private CommandHandler commandHandler;

    /**
     * constructor method.
     * @param commandHandler commandHandler
     */
    public HandleCommand(CommandHandler commandHandler) {
        this.commandHandler = commandHandler;
    }

    @Override
    public void handleMessage(String message, Communicator communicator) { // Dodgy
        log.info("Got message: " + message);

        Message message1 = fromJson(message);

        Map<String, Object> params= new HashMap<>();
        params.put("header", message1.getHeader());
        params.put("body", message1.getBody());
        params.put("response", communicator);

        commandHandler.handleCommand(message1.getHeader(), params);
    }
}
