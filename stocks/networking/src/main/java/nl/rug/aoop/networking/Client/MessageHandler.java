package nl.rug.aoop.networking.Client;

import java.io.PrintWriter;

public interface MessageHandler {
    public void handleMessage(String message);
    public void sendMessages(String message,PrintWriter out);
}
