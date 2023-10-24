package nl.rug.aoop.networking.Server;

/**
 * ConnectionListener interface.
 */
public interface ConnectionListener {
    /**
     * onNewConnection method.
     * @param clientId clientId
     * */
    void onNewConnection(int clientId);
}
