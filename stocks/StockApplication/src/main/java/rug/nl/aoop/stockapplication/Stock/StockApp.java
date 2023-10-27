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
import nl.rug.aoop.networking.Server.Server;
import rug.nl.aoop.stockapplication.Order.Order;
import rug.nl.aoop.stockapplication.StockCommands.StockApplicationCommandHandler;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Stock app.
 */
@Slf4j
public class StockApp{
    private final ExecutorService service;
    private final MessageQueue queue;
    private CommandHandler commandHandler;
    private final HandleCommand handleCommand;
    private Server server;
    private StockExchange stockExchange;
    private SimpleViewFactory simpleViewFactory;

    /**
     * constructor method.
     */
    public StockApp(){
        stockExchange = new StockExchange();
        queue = new ThreadSafeQueue();

        handleCommand = new HandleCommand(new MqProducerCommandHandler(queue).createCommandHandler());

        service = Executors.newCachedThreadPool();

        // Initialize and start the server
        try {
            server = new Server(6200, handleCommand);
            log.info("Server started at port " + server.getPort());
            service.submit(server);

            StockApplicationCommandHandler stockApplicationCommandHandler =
                    new StockApplicationCommandHandler(stockExchange, server);
            commandHandler = stockApplicationCommandHandler.createCommandHandler();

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

                System.out.println("Command -> " + message.getHeader() + " : " +  message.getBody());
                // add to stock orders and resolver there

                Map<String, Object> params = new HashMap<>();
                Order order = stockExchange.toOrder(message);
                params.put("order", order);
                commandHandler.handleCommand(message.getHeader(), params);
            }
            try {
                Thread.sleep(10);
            }catch (InterruptedException e){
                e.printStackTrace();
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

            Message message = new Message("Buy", stockExchange.getListOfStocks().get(2).getSymbol());
            networkProducer.put(message);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}

