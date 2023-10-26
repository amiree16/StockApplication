package nl.rug.aoop.messagequeue;

import lombok.extern.slf4j.Slf4j;
import nl.rug.aoop.messagequeue.Message.Message;
import nl.rug.aoop.messagequeue.Message.NetworkMessage;
import nl.rug.aoop.networking.Client.MessageHandler;
import nl.rug.aoop.networking.Server.Communicator;
import nl.rug.aoop.command.CommandHandler;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static nl.rug.aoop.messagequeue.Message.Message.fromJson;
import static nl.rug.aoop.messagequeue.Message.NetworkMessage.fromJsonWrap;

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
        Map<String, Object> params= new HashMap<>();
        Pattern pattern = Pattern.compile("(\\d+)$");
        Matcher matcher = pattern.matcher(message);
        // Extract the integer at the end
        if (matcher.find()) {
            String integerPart = message.replaceAll("^.*?(\\d+)$", "$1");
            int extractedInt = Integer.parseInt(integerPart);

            // Remove the integer from the original string
            String stringWithoutNumber = message.replaceAll("\\d+$", "");
            message = stringWithoutNumber;
            //log.info("The id: " + extractedInt);
            params.put("id", extractedInt);
        }

        //log.info("Got message: " + message);

        NetworkMessage message1 = fromJsonWrap(message);
        Message message2 = fromJson(message1.getBody());
        params.put("head", message2.getHeader());
        params.put("body", message2.getBody());
        params.put("response", communicator);

        commandHandler.handleCommand(message1.getHeader(), params);
    }
}
