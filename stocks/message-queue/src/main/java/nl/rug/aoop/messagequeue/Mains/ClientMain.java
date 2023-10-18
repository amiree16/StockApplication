package nl.rug.aoop.messagequeue.Mains;

import lombok.extern.slf4j.Slf4j;
import nl.rug.aoop.networking.Client.Client;
import nl.rug.aoop.networking.Client.MessageLogger;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Client main class.
 */
@Slf4j
public class ClientMain {
    /**
     * main function.
     * @param args args
     */
    public static void main(String[] args){
        ExecutorService executor = Executors.newSingleThreadExecutor();
        try{
            Client client = new Client(new InetSocketAddress("localhost", 6200), new MessageLogger());
            // This will run your client in a new thread
            log.info("Client connected to server");
            client.run();
        } catch (IOException e) {
            log.error("Client could not connect to server", e);
        } finally {
            executor.shutdown();
        }
    }
}
