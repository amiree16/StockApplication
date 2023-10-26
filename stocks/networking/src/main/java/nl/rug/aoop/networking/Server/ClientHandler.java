package nl.rug.aoop.networking.Server;

import lombok.extern.slf4j.Slf4j;
import nl.rug.aoop.networking.Client.MessageHandler;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.ArrayList;

/**
 * ClientHandler handles new connections in Server.
 *
 */

@Slf4j
public class ClientHandler implements Runnable, Communicator {
    private Socket socket;
    private final BufferedReader in;
    private final PrintWriter out;
    private int id;
    private boolean running = false;
    private final MessageHandler messageHandler;
    private ArrayList<Integer> listOfID;

    /**
     * Constructor method.
     * @param socket socket
     * @param id id
     * @param messageHandler messageHandler
     */
    public ClientHandler(Socket socket, int id, MessageHandler messageHandler)
            throws IOException {
        this.socket = socket;
        this.id = id;
        this.messageHandler = messageHandler;
        in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        out = new PrintWriter(socket.getOutputStream(), true);
    }

    @Override
    public void run(){
        running = true;
        //write output to the user
        out.println("Hello, enter END to exit");
        //read input and echo it back
        while(running){
            try {
                String fromClient = in.readLine();
                if (fromClient == null || fromClient.trim().equalsIgnoreCase("END")) {
                    terminate();
                    log.info("Client connection ended ( id : "+ id + ")");
                    break; // else runs recursively
                }
                log.info("Received from client with id " + id + ": " + fromClient);
                //sendMessages(fromClient);
                fromClient = fromClient + id;
                messageHandler.handleMessage(fromClient, this);
                break;
            } catch (IOException e) {
                log.error("Error reading string from client ", id);
            }
        }
    }
    /**
     * terminates a connection to a server and closes the socket.
     *
     */

    @Override
    public void terminate(){
        running = false;
        try {
            this.socket.close();
        } catch (IOException e) {
            log.error("Could not close the socket", e);
        }
    }

    @Override
    public void sendMessages(String message ){
        out.println(message);
    }
    public void sendMessagesBack(String message ){
        out.println(message);
    }
    public int getId(){
        return id;
    }
}
