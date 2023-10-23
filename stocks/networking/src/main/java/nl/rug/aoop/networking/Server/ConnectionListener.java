package nl.rug.aoop.networking.Server;

public interface ConnectionListener {
        void onNewConnection(int clientId);
}
