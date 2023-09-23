package nl.rug.aoop.messagequeue.Client;

import lombok.extern.slf4j.Slf4j;
import nl.rug.aoop.messagequeue.Client.MessageHandler;

@Slf4j
public class MessageLogger implements MessageHandler {
    @Override
    public void handleMessage(String message) {
        log.info("Got message: " + message);
    }
}
