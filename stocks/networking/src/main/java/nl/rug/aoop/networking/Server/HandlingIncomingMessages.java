package nl.rug.aoop.networking.Server;

import nl.rug.aoop.networking.Client.MessageHandler;

public interface HandlingIncomingMessages {
    void sendMessages(String message);
    //voidTerminate;
}
