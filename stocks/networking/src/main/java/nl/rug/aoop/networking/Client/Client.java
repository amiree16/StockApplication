package nl.rug.aoop.networking.Client;

import lombok.extern.slf4j.Slf4j;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetSocketAddress;
import java.net.Socket;

@Slf4j
public class Client implements Runnable{
    private InetSocketAddress address;
    public static final int TIMEOUT = 1000;
    private Socket socket;
    private BufferedReader in;
    private PrintWriter out;
    private boolean running = false;
    public boolean connected = false;
    private MessageHandler messageHandler;
    public Client(InetSocketAddress address, MessageHandler messageHandler) throws IOException {
        this.address = address;
        this.messageHandler = messageHandler;
        initSocket(address);
    }

    public void initSocket(InetSocketAddress address) throws IOException{
        this.socket = new Socket();
        this.socket.connect(address, TIMEOUT);
        if(!this.socket.isConnected()){
            log.error("Socket didn't connect with the port" + address.getPort());
            throw new IOException("Error: Socket didn't connect");
        }
        connected = true;
        in = new BufferedReader(new InputStreamReader(this.socket.getInputStream()));
        out = new PrintWriter(this.socket.getOutputStream());
    }
    public void run(){
        running = true;
        while(running){
            try{
                String incomingMessage = in.readLine();
                if(incomingMessage == null){
                    terminate();
                    break;
                }
                log.info("Server sent" + incomingMessage);
                //capture input from the user
                //send it to the server
                messageHandler.handleMessage(incomingMessage, true, out);
            }
            catch(IOException e){
                log.error("Could not read line from server: ", e);
            }
        }
    }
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

    public boolean isConnected() {
        return connected;
    }

    public Boolean isRunning() {
        return running;
    }
    public void sendMessage(String message) {
        out.println(message);
        out.flush();
    }
}
