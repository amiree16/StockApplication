package rug.nl.aoop.stockapplication;

import lombok.extern.slf4j.Slf4j;
import nl.rug.aoop.messagequeue.Producer.NetworkProducer;
import nl.rug.aoop.networking.Client.Client;

import java.io.IOException;

/**
 * main class.
 */
@Slf4j
public class Main {
    /**
     * main method.
     * @param args args
     */
    public static void main(String[] args) throws IOException {
        StockApp stockApp = new StockApp();
        stockApp.testSend();
        //stockApp.testRead();
        stockApp.start();
    }
}
