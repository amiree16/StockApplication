package nl.rug.aoop.networking.Client;

//import nl.rug.aoop.messagequeue.Message.Message;
import nl.rug.aoop.networking.Server.Communicator;

/**
 * Message handler interface.
 */
public interface MessageHandler {
    /**
     * handleMessage method.
     * @param message message
     * @param handle handle
     */
    void handleMessage(String message, Communicator handle);
}
