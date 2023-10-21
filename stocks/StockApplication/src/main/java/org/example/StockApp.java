package org.example;

import lombok.extern.slf4j.Slf4j;
import nl.rug.aoop.command.CommandHandler;
import nl.rug.aoop.initialization.SimpleViewFactory;
import nl.rug.aoop.messagequeue.HandleCommand;
import nl.rug.aoop.messagequeue.MessageQueue.ThreadSafeQueue;
import nl.rug.aoop.messagequeue.Producer.MqPutCommand;
import nl.rug.aoop.messagequeue.Producer.NetworkProducer;
import nl.rug.aoop.networking.Server.Server;

import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

@Slf4j
public class StockApp {
    private ExecutorService service;
    private ThreadSafeQueue queue;
    private CommandHandler commandHandler;
    private HandleCommand handleCommand;
    private Server server;
    private StockExchange stockExchange;
    private SimpleViewFactory simpleViewFactory;
    public StockApp () {
        service = Executors.newCachedThreadPool();
        queue = new ThreadSafeQueue();
        commandHandler = new CommandHandler();
        commandHandler.registerCommand("Buy", new BuyStock());
        handleCommand = new HandleCommand(commandHandler);
        //NetworkProducer networkProducer = new NetworkProducer();

        // Initialize and start the server
        server = null;
        try {
            server = new Server(6200, handleCommand);
        } catch (IOException e) {
            log.error("Could not start application");
        }
        log.info("Server started at port " + server.getPort());
        service.submit(server);

        stockExchange = new StockExchange();
        // Create and display the view
        simpleViewFactory = new SimpleViewFactory();
        simpleViewFactory.createView(stockExchange);
    }
    public void start(){
        while(server.isRunning()){
            queue.dequeue();
        }
    }
}

