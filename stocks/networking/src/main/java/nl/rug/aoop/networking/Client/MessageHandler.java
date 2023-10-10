package nl.rug.aoop.networking.Client;

//import nl.rug.aoop.messagequeue.Message;
import nl.rug.aoop.networking.Server.HandlingIncomingMessages;

/**
 * Message handler interface.
 */
public interface MessageHandler {
    /**
     * handle message method.
     * @param message message
     */
    void handleMessage(String message, HandlingIncomingMessages handle);
}
