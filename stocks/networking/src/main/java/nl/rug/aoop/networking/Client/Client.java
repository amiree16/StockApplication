package nl.rug.aoop.networking.Client;

import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import nl.rug.aoop.networking.Server.Communicator;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Client class.
 */
@Slf4j
@Getter
public class Client implements Runnable, Communicator{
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
    private int id = -1;
    @Getter
    private String latestMessage = null;

    /**
     * Constructor method.
     * @param address address
     */
    public Client(InetSocketAddress address) throws IOException {
        this.address = address;
        initSocket(address);
    }

    /**
     * initSocket method.
     * @param address address
     */
    public void initSocket(InetSocketAddress address) throws IOException{
        this.socket = new Socket();
        this.socket.connect(address, TIMEOUT);
        if(!this.socket.isConnected()){
            log.error("Socket didn't connect with the port" + address.getPort());
            throw new IOException("Error: Socket didn't connect");
        }
        connected = true;
        in = new BufferedReader(new InputStreamReader(this.socket.getInputStream()));
        out = new PrintWriter(this.socket.getOutputStream(),true);
        startListening();
    }

    @Override
    public void run(){
        running = true;
        String fromServer = null;
        Scanner input = new Scanner(System.in);
        while(running){
            try {
                fromServer = in.readLine();
                log.info("Server sent: " + fromServer);
                fromServer = input.nextLine();

                id = convertID(fromServer);
                if (fromServer == null || fromServer.trim().equalsIgnoreCase("END")){
                    terminate();
                    break;
                }
                sendMessages(fromServer+id);
                break;
            }catch (IOException e){
                log.error("Couldn't read from the server", e);
            }
        }
        input.close();
    }

    /**
     * startListening method.
     */
    public void startListening() {
        Thread listeningThread = new Thread(() -> {
            while (connected) {
                try {
                    String fromServer = in.readLine();
                    if (fromServer != null) {
                        log.info("Server sent: " + fromServer);
                        latestMessage = fromServer;
                    }
                } catch (IOException | NullPointerException e) {
                    log.error("Error reading message from server", e);
                }
            }
        });
        listeningThread.start();
    }

    /**
     * terminate connection to server.
     */
    @Override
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

    @Override
    public void sendMessages(String message) {
        out.println(message);
    }

    /**
     * convertId method.
     * @param string string
     * @return int
     */

    public int convertID(String string){
        Pattern pattern = Pattern.compile("\\d+$");
        // \d is the regex for a digit, + means one or more, and $ signifies the end of the line
        Matcher matcher = pattern.matcher(string);
        int number = Integer.parseInt(matcher.group());
        return number;
    }
}
