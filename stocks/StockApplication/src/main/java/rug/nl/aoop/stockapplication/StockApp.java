package rug.nl.aoop.stockapplication;

import lombok.extern.slf4j.Slf4j;
import nl.rug.aoop.command.CommandHandler;
import nl.rug.aoop.initialization.SimpleViewFactory;
import nl.rug.aoop.messagequeue.HandleCommand;
import nl.rug.aoop.messagequeue.Message.Message;
import nl.rug.aoop.messagequeue.MessageQueue.MessageQueue;
import nl.rug.aoop.messagequeue.MessageQueue.ThreadSafeQueue;
import nl.rug.aoop.messagequeue.MessageQueue.UnorderedQueue;
import nl.rug.aoop.messagequeue.Producer.NetworkProducer;
import nl.rug.aoop.messagequeue.QueueCommands.MqPutCommand;
import nl.rug.aoop.networking.Client.Client;
import nl.rug.aoop.networking.Server.ConnectionListener;
import nl.rug.aoop.networking.Server.Server;
import rug.nl.aoop.stockapplication.StockCommands.StockApplicationCommandHandler;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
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
    private List<Stock> listOfStocks;
    private List<Trader> listOfTrader;

    /**
     * constructor method.
     */
    public StockApp() throws IOException{
        stockExchange = new StockExchange();
        queue = new ThreadSafeQueue();

        listOfStocks = stockExchange.getListOfStocks();
        listOfTrader = stockExchange.getListOfTraders();

        //System.out.println(listOfTrader.get(1).getOwnedStocks());

        StockApplicationCommandHandler stockApplicationCommandHandler = new StockApplicationCommandHandler(listOfStocks); // stock list to add
        commandHandler = stockApplicationCommandHandler.createCommandHandler();
        commandHandler.registerCommand("MqPut", new MqPutCommand(queue));
        handleCommand = new HandleCommand(commandHandler);

        service = Executors.newCachedThreadPool();

        // Initialize and start the server
        server = null;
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
            //server.addConnectionListener(this);
            Message message = queue.dequeue();
            if (message == null) {
                long waitTime = 4000;
                try {
                    Thread.sleep(waitTime);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }else{
                System.out.println("SUgi pl" + message.getBody()); // null is being dequed so can't access body
            }

        }
    }

    public void testSend(){
        try {
            Client client = new Client(new InetSocketAddress("localhost", 6200));
            NetworkProducer networkProducer = new NetworkProducer(client);

            Message message = new Message("MqPut", listOfStocks.get(2).getSymbol());
            networkProducer.put(message);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    public void testRead(){
        for(Trader trader : listOfTrader){
            System.out.println(trader.getName());
            for(Map.Entry<String,Integer> entry : trader.getStockPortfolio().getOwnedShares().entrySet()){
                System.out.println(entry.getKey() + " : " +  entry.getValue());
            }
        }
    }

    @Override
    public void onNewConnection(int clientId) {
        System.out.println("New client connected: " + clientId);


        //Additional logic goes here...
    }
}

