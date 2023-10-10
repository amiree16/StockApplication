package nl.rug.aoop.networking.Server;

import nl.rug.aoop.networking.Client.MessageHandler;

import java.io.IOException;

public interface HandlingIncomingMessages {
    void sendMessages(String message);
    //voidTerminate;
}
