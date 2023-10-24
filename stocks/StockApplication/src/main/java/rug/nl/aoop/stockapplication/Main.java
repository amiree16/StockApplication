package rug.nl.aoop.stockapplication;

import lombok.extern.slf4j.Slf4j;
import nl.rug.aoop.messagequeue.Producer.NetworkProducer;
import nl.rug.aoop.networking.Client.Client;

/**
 * main class.
 */
@Slf4j
public class Main {
    /**
     * main method.
     * @param args args
     */
    public static void main(String[] args) {
        StockApp stockApp = new StockApp();
        stockApp.start();
    }
}
