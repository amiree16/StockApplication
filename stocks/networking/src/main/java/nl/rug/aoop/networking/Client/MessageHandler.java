package nl.rug.aoop.networking.Client;

import java.io.PrintWriter;

public interface MessageHandler {
    void handleMessage(String message);
}
