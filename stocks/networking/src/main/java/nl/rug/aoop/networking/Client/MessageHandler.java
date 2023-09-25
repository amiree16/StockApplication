package nl.rug.aoop.networking.Client;

import java.io.PrintWriter;

public interface MessageHandler {
    public default void handleMessage(String message, Boolean sendMessages, PrintWriter out){
        if(sendMessages){
            out.println(message);
        }
    }
}
