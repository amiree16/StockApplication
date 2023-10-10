package nl.rug.aoop.networking.Server;

import lombok.extern.slf4j.Slf4j;
import nl.rug.aoop.command.CommandHandler;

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
        CommandHandler commandHandler = new CommandHandler();
        // register server commands
        try{

            Server server = new Server(6200,commandHandler);
            log.info("Server started at port" + server.getPort());
            service.submit(server);
        } catch(IOException e){
            log.error("Could not start server ", e);
        }
    }
}
