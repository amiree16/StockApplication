package nl.rug.aoop.networking.Server;

import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import nl.rug.aoop.networking.Client.MessageHandler;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Server class.
 */
@Slf4j
@Getter
public class Server implements Runnable {
    private final int port;
    private ServerSocket serverSocket;

    private boolean running = false;
    private int id = 0;
    private ExecutorService service;
    private MessageHandler messageHandler;
    private Map<Integer, ClientHandler> clientHandlerMap = new ConcurrentHashMap<>();

    /**
     * Constructor method.
     *
     * @param port           port
     * @param messageHandler messageHandler
     */

    public Server(int port, MessageHandler messageHandler) throws IOException {
        serverSocket = new ServerSocket(port);
        this.port = port;
        this.messageHandler = messageHandler;
        this.service = Executors.newCachedThreadPool();

    }

    public int getPort() {
        return this.serverSocket.getLocalPort();
    }

    @Override
    public void run() {
        //Start the server:
        running = true;
        while (running) {
            try {
                Socket socket = this.serverSocket.accept();
                //Every time we have a new connection, we create a new ClientHandler
                log.info("New connection from client " + id);

                ClientHandler clientHandler = new ClientHandler(socket, id, messageHandler);
                clientHandlerMap.put(id, clientHandler);
                this.service.submit(clientHandler); // submits with a thread pole and will start it
                id++;
            } catch (IOException e) {
                log.error("Socket error", e);
            }
        }
    }

    /**
     * method to terminate server.
     */
    public void terminate() {
        //Terminate the server
        running = false;
        this.service.shutdown();
    }

    public boolean isRunning() {
        return this.running;
    }

    public void sendMessageToAllClients(String message) {
        for (ClientHandler handler : clientHandlerMap.values()) {
            handler.sendMessages(message);
        }
    }

    public void sendTrader(int idClientHandler, String message) {
        for (ClientHandler handler : clientHandlerMap.values()) {
            clientHandlerMap.get(idClientHandler).equals(handler.getId());
            handler.sendMessages(message);
            break;
        }
    }
}
