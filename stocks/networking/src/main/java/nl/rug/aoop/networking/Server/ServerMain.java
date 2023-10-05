package nl.rug.aoop.networking.Server;

import lombok.extern.slf4j.Slf4j;
import nl.rug.aoop.networking.command.CommandHandler;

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
            CommandHandler commandHandler = new CommandHandler();
            Server server = new Server(6200,commandHandler);
            log.info("Server started at port" + server.getPort());
            service.submit(server);
        } catch(IOException e){
            log.error("Could not start server ", e);
        }
    }
}
