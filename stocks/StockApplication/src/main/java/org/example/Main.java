package org.example;

import lombok.extern.slf4j.Slf4j;
import nl.rug.aoop.command.CommandHandler;
import nl.rug.aoop.initialization.SimpleViewFactory;
import nl.rug.aoop.messagequeue.HandleCommand;
import nl.rug.aoop.messagequeue.MessageQueue.ThreadSafeQueue;
import nl.rug.aoop.messagequeue.Producer.MqPutCommand;
import nl.rug.aoop.model.StockExchangeDataModel;
import nl.rug.aoop.networking.Server.Server;
import org.yaml.snakeyaml.Yaml;
import org.yaml.snakeyaml.constructor.Constructor;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.FileNotFoundException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

@Slf4j
public class Main {
    public static void main(String[] args) {
        ExecutorService service = Executors.newCachedThreadPool();

        // Set up a shutdown hook to properly close the ExecutorService
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            service.shutdown();
            try {
                if (!service.awaitTermination(800, TimeUnit.MILLISECONDS)) {
                    service.shutdownNow();
                }
            } catch (InterruptedException e) {
                service.shutdownNow();
            }
        }));

        try{
            ThreadSafeQueue queue = new ThreadSafeQueue();
            CommandHandler commandHandler = new CommandHandler();
            commandHandler.registerCommand("MqPut", new MqPutCommand(queue));
            HandleCommand handleCommand = new HandleCommand(commandHandler);

            // Initialize and start the server
            Server server = new Server(6200, handleCommand);
            log.info("Server started at port " + server.getPort());
            service.submit(server);

            // Load the YAML configuration\
            try {
                StockApp stockApp = new StockApp();
                // Create and display the view
                SimpleViewFactory simpleViewFactory = new SimpleViewFactory();
                simpleViewFactory.createView(stockApp);

            } catch (Exception e) { // other exceptions...
                log.error("Could not start application", e);
            }

        } catch(FileNotFoundException e){
            log.error("YAML file not found", e);
        } catch(Exception e){ // catch other exceptions here that might be thrown by your server, view, etc.
            log.error("Could not start application", e);
        }
    }
}
