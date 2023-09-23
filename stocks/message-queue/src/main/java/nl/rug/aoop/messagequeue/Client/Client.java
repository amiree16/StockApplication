package nl.rug.aoop.messagequeue.Client;

import lombok.extern.slf4j.Slf4j;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetSocketAddress;
import java.net.Socket;

@Slf4j
public class Client {
    private InetSocketAddress address;
    public static final int TIMEOUT = 1000;
    private Socket socket;
    private final BufferedReader in;
    private final PrintWriter out;
    private boolean running = false;
    public boolean connected = false;
    private MessageHandler messageHandler;
    public Client(InetSocketAddress address, MessageHandler messageHandler) throws IOException {
        this.address = address;
        this.socket.connect(address, TIMEOUT);
        if(!this.socket.isConnected()){
            log.error("Socket didn't connect at port" + address.getPort());
            throw new IOException("Socket didn't connect");
        }
        connected = true;
        in = new BufferedReader(new InputStreamReader(this.socket.getInputStream()));
        out = new PrintWriter(this.socket.getOutputStream());
    }
    public void run(){
        running = true;
        while(running){
            try{
                String fromServer = in.readLine();
                log.info("Server sent" + fromServer);
                //capture input from the user
                //send it to the server
                messageHandler = new MessageLogger();
                messageHandler.handleMessage(fromServer);
            }
            catch(IOException e){
                log.error("Could not read line from server: ", e);
            }
        }
    }

    public void terminate(){
        running = false;

    }
}
