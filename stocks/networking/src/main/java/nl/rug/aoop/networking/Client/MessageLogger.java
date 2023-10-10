package nl.rug.aoop.networking.Client;

import lombok.extern.slf4j.Slf4j;
import nl.rug.aoop.networking.Server.HandlingIncomingMessages;

/**
 * Message Logger class.
 */
@Slf4j
public class MessageLogger implements MessageHandler {
    /**
     * handleMessage method from interface.
     * @param message message
     */
    @Override
    public void handleMessage(String message, HandlingIncomingMessages handlingIncomingMessages) {
        log.info("Got message: " + message);
    }
}
