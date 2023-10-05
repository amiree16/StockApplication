package nl.rug.aoop.networking.Client;

/**
 * Message handler interface.
 */
public interface MessageHandler {
    /**
     * handle message method.
     * @param message message
     */
    void handleMessage(String message);
}
