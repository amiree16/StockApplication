package nl.rug.aoop.networking.Client;

//import nl.rug.aoop.messagequeue.MessageQueue.Message;
import nl.rug.aoop.networking.Server.Communicator;

/**
 * Message handler interface.
 */
public interface MessageHandler {
    /**
     * handle message method.
     * @param message message
     */
    void handleMessage(String message, Communicator handle);
}
