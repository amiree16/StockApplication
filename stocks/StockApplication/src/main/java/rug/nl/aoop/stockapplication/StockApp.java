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
import nl.rug.aoop.messagequeue.QueueCommands.MqPollCommand;
import nl.rug.aoop.messagequeue.QueueCommands.MqPutCommand;
import nl.rug.aoop.networking.Client.Client;
import nl.rug.aoop.networking.Server.ConnectionListener;
import nl.rug.aoop.networking.Server.Server;
import rug.nl.aoop.stockapplication.StockCommands.BuyStock;
import rug.nl.aoop.stockapplication.StockCommands.StockApplicationCommandHandler;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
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
    public StockApp() throws IOException{
        stockExchange = new StockExchange();
        queue = new ThreadSafeQueue();


        listOfStocks = stockExchange.getListOfStocks();
        listOfTrader = stockExchange.getListOfTraders();

        StockApplicationCommandHandler stockApplicationCommandHandler = new StockApplicationCommandHandler(listOfTrader,listOfStocks); // stock list to add
        commandHandler = stockApplicationCommandHandler.createCommandHandler();
        //CommandHandler commandHandler = new CommandHandler();
        commandHandler.registerCommand("MqPut", new MqPutCommand(queue));
        handleCommand = new HandleCommand(commandHandler);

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
            if (message == null) {

            }else {
                //I receive a message order. We need to do this because this is how the application is supposed to work.
                //The trader sends an order that we enque to our queue of buys/sells
                //Then we try to solve this order of either a buy or a sell
                //Here I receive the order that was enqued and get all the parameters we need from the body
                Message messageOrder;
                if (message.getHeader().equals("BuyMqPut")) {
                    messageOrder = new Message("Buy", message.getBody());
                } else {
                    messageOrder = new Message("Sell", message.getBody());
                }
                String[] parts = messageOrder.getBody().split(" ");
                String symbol = parts[0];
                double amount = Integer.parseInt(parts[1]);
                double limit = Integer.parseInt(parts[2]);
                Integer id = Integer.parseInt(parts[3]);
                Map<String, Object> params = new HashMap<>();
                params.put("head", messageOrder.getHeader());
                params.put("symbol", symbol);
                params.put("amount", amount);
                params.put("limit", limit);
                params.put("queue", queue);
                params.put("id", id);
                if(messageOrder.getHeader().equals("Buy")) {
                    commandHandler.handleCommand("Buy", params);
                }
                else{
                    commandHandler.handleCommand("Sell",params);
                }

                //System.out.println("SUgi pl" + message.getBody());// null is being dequed so can't access body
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
            for(Map.Entry<String,Double> entry : trader.getStockPortfolio().getOwnedShares().entrySet()){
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

