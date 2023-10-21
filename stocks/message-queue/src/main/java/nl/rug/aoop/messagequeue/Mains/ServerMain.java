package nl.rug.aoop.messagequeue.Mains;

import lombok.extern.slf4j.Slf4j;
import nl.rug.aoop.command.CommandHandler;
import nl.rug.aoop.messagequeue.HandleCommand;
import nl.rug.aoop.messagequeue.MessageQueue.ThreadSafeQueue;
import nl.rug.aoop.messagequeue.QueueCommands.MqProducerCommandHandler;
import nl.rug.aoop.messagequeue.QueueCommands.MqPutCommand;
import nl.rug.aoop.networking.Server.Server;

import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Server main class.
 */
@Slf4j
public class ServerMain {
    /**
     * main method.
     * @param args args
     */
    public static void main(String[] args){
        ExecutorService service = Executors.newCachedThreadPool();
        try{
            ThreadSafeQueue queue = new ThreadSafeQueue();
            MqProducerCommandHandler commandHandler = new MqProducerCommandHandler(queue);
            HandleCommand handleCommand = new HandleCommand(commandHandler.createCommandHandler());

            // change message handler implementation to handle command
            Server server = new Server(6200, handleCommand);
            log.info("Server started at port" + server.getPort());
            service.submit(server);
        } catch(IOException e){
            log.error("Could not start server ", e);
        }
    }
}
