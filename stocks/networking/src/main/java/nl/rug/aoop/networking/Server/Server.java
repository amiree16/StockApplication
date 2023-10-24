package nl.rug.aoop.networking.Server;

import lombok.extern.slf4j.Slf4j;
import nl.rug.aoop.networking.Client.MessageHandler;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Server class.
 */
@Slf4j
public class Server implements Runnable{
    private final int port;
    private ServerSocket serverSocket;

    private boolean running = false;
    private int id = 0;
    private ExecutorService service;
    private MessageHandler messageHandler;
    private List<ConnectionListener> listeners = new ArrayList<>();

    /**
     * Constructor method.
     * @param port port
     * @param messageHandler messageHandler
     */

    public Server(int port, MessageHandler messageHandler) throws IOException {
        serverSocket = new ServerSocket(port);
        this.port = port;
        this.messageHandler = messageHandler;
        this.service = Executors.newCachedThreadPool();
    }

    public ServerSocket getServerSocket() {
        return serverSocket;
    }

    public int getPort(){
        return this.serverSocket.getLocalPort();
    }

    public int getId() {
        return id;
    }

    @Override
    public void run(){
        //Start the server:
        running = true;
        while(running){
            try {
                Socket socket = this.serverSocket.accept();
                //Every time we have a new connection, we create a new ClientHandler
                log.info("New connection from client " + id);
                for (ConnectionListener listener : listeners) {
                    listener.onNewConnection(id);
                }
                ClientHandler clientHandler = new ClientHandler(socket, id, messageHandler);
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
    public void terminate(){
        //Terminate the server
        running = false;
        this.service.shutdown();
    }
    /**
     * method to know if server is running based on a boolean which changes when server runs or is terminated.
     * @return bool
     */
    public void addConnectionListener(ConnectionListener listener) {
        listeners.add(listener);
    }

    public boolean isRunning(){
        return this.running;
    }

}
