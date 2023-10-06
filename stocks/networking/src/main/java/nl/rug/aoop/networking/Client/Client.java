package nl.rug.aoop.networking.Client;

import lombok.extern.slf4j.Slf4j;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.Scanner;

/**
 * Client class.
 */
@Slf4j
public class Client implements Runnable{
    private InetSocketAddress address;
    /**
     * TIMEOUT.
     */
    public static final int TIMEOUT = 1000;
    private Socket socket;
    private BufferedReader in;
    private PrintWriter out;
    private boolean running = false;
    private boolean connected = false;
    private MessageHandler messageHandler;

    /**
     * Constructor method.
     * @param address address
     * @param messageHandler messageHandler
     *
     */
    public Client(InetSocketAddress address, MessageHandler messageHandler) throws IOException {
        this.address = address;
        this.messageHandler = messageHandler;
        initSocket(address);
    }

    /**
     * initSocket method.
     * @param address address
     */
    public void initSocket(InetSocketAddress address) throws IOException{
        this.socket = new Socket();
        this.socket.connect(address, TIMEOUT);// issue here when running client main connection is refused
        if(!this.socket.isConnected()){
            log.error("Socket didn't connect with the port" + address.getPort());
            throw new IOException("Error: Socket didn't connect");
        }
        connected = true;
        in = new BufferedReader(new InputStreamReader(this.socket.getInputStream()));
        out = new PrintWriter(this.socket.getOutputStream(),true);
    }

    @Override
    public void run(){
        running = true;
        String fromServer = null;
        Scanner input = new Scanner(System.in); // why are we using a scanner??
        // we can just use in (BufferReader)
        while(running){
            try {
                fromServer = in.readLine();
                log.info("Server sent: " + fromServer);
                fromServer = input.nextLine();
                if (fromServer == null) {
                    terminate();
                    break;
                }
                //capture input from the user
                //send it to the server
                out.println(fromServer);
                messageHandler.handleMessage(fromServer); // shouldn't this again be inside the try
            }catch (IOException e){
                log.error("Couldn't read from the server", e);
            }
            // shouldn't this be inside the try??
        }
        input.close();
    }

    /**
     * terminate connection to server.
     */

    public void terminate(){
        running = false;
        connected = false;
        try {
            if (in != null) {
                in.close();
            }
            if (out != null) {
                out.close();
            }
            if (socket != null && !socket.isClosed()) {
                socket.close();
            }
        } catch (IOException e) {
            log.error("Error closing client resources: ", e);
        }
    }

    /**
     * method to know if client is connected based on a boolean which changes when connection runs or is terminated.
     * @return bool
     */

    public boolean isConnected() {
        return connected;
    }

    public Boolean isRunning() {
        return running;
    }

    /**
     * sendMessage method.
     * @param message message
     */
    public void sendMessage(String message) {
        out.println(message);
    }
}
