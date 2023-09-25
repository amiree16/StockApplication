package nl.rug.aoop.networking.Client;

import lombok.extern.slf4j.Slf4j;

import java.io.PrintWriter;

@Slf4j
public class MessageLogger implements MessageHandler {
    @Override
    public void handleMessage(String message) {
        log.info("Got message: " + message);
    }
    @Override
    public void sendMessages(String message,PrintWriter out){
        out.println(message);
        out.flush();
    }
}
