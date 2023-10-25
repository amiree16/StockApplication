package rug.nl.aoop.stockapplication.Stock;

import lombok.extern.slf4j.Slf4j;
import nl.rug.aoop.command.CommandHandler;
import nl.rug.aoop.initialization.SimpleViewFactory;
import nl.rug.aoop.messagequeue.HandleCommand;
import nl.rug.aoop.messagequeue.Message.Message;
import nl.rug.aoop.messagequeue.MessageQueue.MessageQueue;
import nl.rug.aoop.messagequeue.MessageQueue.ThreadSafeQueue;
import nl.rug.aoop.messagequeue.Producer.NetworkProducer;
import nl.rug.aoop.messagequeue.QueueCommands.MqProducerCommandHandler;
import nl.rug.aoop.networking.Client.Client;
import nl.rug.aoop.networking.Server.ConnectionListener;
import nl.rug.aoop.networking.Server.Server;
import rug.nl.aoop.stockapplication.StockCommands.StockApplicationCommandHandler;
import rug.nl.aoop.stockapplication.Trader;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Stock app.
 */
@Slf4j
public class StockApp implements ConnectionListener {
    private final ExecutorService service;
    private final MessageQueue queue;
    private CommandHandler commandHandler;
    private final HandleCommand handleCommand;
    private Server server;
    private StockExchange stockExchange;
    private SimpleViewFactory simpleViewFactory;
    private int id;
    private final List<Stock> listOfStocks;
    private final List<Trader> listOfTrader;

    /**
     * constructor method.
     */
    public StockApp(){
        stockExchange = new StockExchange();
        queue = new ThreadSafeQueue();

        listOfStocks = stockExchange.getListOfStocks();
        listOfTrader = stockExchange.getListOfTraders();

        StockApplicationCommandHandler stockApplicationCommandHandler =
                new StockApplicationCommandHandler(listOfTrader,listOfStocks);
        commandHandler = stockApplicationCommandHandler.createCommandHandler();

        handleCommand = new HandleCommand(new MqProducerCommandHandler(queue).createCommandHandler());

        service = Executors.newCachedThreadPool();

        // Initialize and start the server
        try {
            server = new Server(6200, handleCommand);
            log.info("Server started at port " + server.getPort());
            service.submit(server);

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
            Message message = queue.dequeue();
            if (message != null) {

                Map<String, Object> params = new HashMap<>();

                String[] parts = message.getBody().split(" ");
                // error with parsing doubles
                String symbol = parts[0];
                double amount = Double.parseDouble(parts[1]);
                double price = Double.parseDouble(parts[2]);
                int id = Integer.parseInt(parts[3]);
                params.put("symbol", symbol);
                params.put("amount", amount);
                params.put("price", price);
                params.put("id", id);

                System.out.println("Command -> " + message.getHeader() + " : " +  message.getBody());

                commandHandler.handleCommand(message.getHeader(), params);
            }
        }
    }

    /**
     * test send method.
     */
    public void testSend(){
        try {
            Client client = new Client(new InetSocketAddress("localhost", 6200));
            NetworkProducer networkProducer = new NetworkProducer(client);

            Message message = new Message("Buy", listOfStocks.get(2).getSymbol());
            networkProducer.put(message);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void onNewConnection(int clientId) {
        System.out.println("New client connected: " + clientId);
        //Additional logic goes here...
    }

    public void terminate(){
        server.terminate();
    }

}

