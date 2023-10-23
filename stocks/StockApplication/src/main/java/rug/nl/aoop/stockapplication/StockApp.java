package rug.nl.aoop.stockapplication;

import lombok.extern.slf4j.Slf4j;
import nl.rug.aoop.command.CommandHandler;
import nl.rug.aoop.initialization.SimpleViewFactory;
import nl.rug.aoop.messagequeue.HandleCommand;
import nl.rug.aoop.messagequeue.MessageQueue.MessageQueue;
import nl.rug.aoop.messagequeue.MessageQueue.ThreadSafeQueue;
import nl.rug.aoop.networking.Server.ConnectionListener;
import nl.rug.aoop.networking.Server.Server;
import rug.nl.aoop.stockapplication.StockCommands.StockApplicationCommandHandler;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Stock app.
 */
@Slf4j
public class StockApp implements ConnectionListener {
    private ExecutorService service;
    private MessageQueue queue;
    private CommandHandler commandHandler;
    private HandleCommand handleCommand;
    private Server server;
    private StockExchange stockExchange;
    private SimpleViewFactory simpleViewFactory;
    private int id;

    /**
     * constructor method.
     */
    public StockApp(){
        service = Executors.newCachedThreadPool();
        queue = new ThreadSafeQueue();
        List <Stock> stockList = new ArrayList<>();
        StockApplicationCommandHandler stockApplicationCommandHandler = new StockApplicationCommandHandler(stockList); // stock list to add
        commandHandler = stockApplicationCommandHandler.createCommandHandler();
        handleCommand = new HandleCommand(commandHandler);
        //NetworkProducer networkProducer = new NetworkProducer();

        // Initialize and start the server
        server = null;
        try {
            server = new Server(6200, handleCommand);
            log.info("Server started at port " + server.getPort());
            service.submit(server);
            stockExchange = new StockExchange();
            // Create and display the view
            simpleViewFactory = new SimpleViewFactory();
            simpleViewFactory.createView(stockExchange);
        } catch (IOException e) {
            log.error("Could not start application");
        }
    }

    /**
     * start method.
     */
    public void start(){
        while(server.isRunning()){
            server.addConnectionListener(this);
            break;
        }
    }

    @Override
    public void onNewConnection(int clientId) {
        System.out.println("New client connected: " + clientId);
        // Additional logic goes here...
    }

}

