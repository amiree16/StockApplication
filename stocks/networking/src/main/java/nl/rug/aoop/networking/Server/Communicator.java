package nl.rug.aoop.networking.Server;

/**
 * Communicator interface.
 */
public interface Communicator {
    /**
     * sendMessages method.
     * @param message message
     */
    void sendMessages(String message);

    /**
     * terminate method.
     */
    void terminate();
}
