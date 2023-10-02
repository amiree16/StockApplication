package nl.rug.aoop.networking.Server;

import lombok.extern.slf4j.Slf4j;
import nl.rug.aoop.networking.Client.MessageHandler;
import nl.rug.aoop.networking.command.CommandHandler;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
@Slf4j
public class ClientHandler implements Runnable{
    private Socket socket;
    private final BufferedReader in;
    private final PrintWriter out;
    private int id;
    private boolean running = false;
    private MessageHandler messageHandler;
    private final CommandHandler commandHandler;
    //private LogbackMDCAdapter commandMap;

    public ClientHandler(Socket socket, int id, MessageHandler messageHandler, CommandHandler commandHandler) throws IOException {
        this.socket = socket;
        this.id = id;
        this.messageHandler = messageHandler;
        in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        out = new PrintWriter(socket.getOutputStream());
        this.commandHandler = commandHandler;
    }
    @Override
    public void run(){
        running = true;
        //write output to the user
        out.println("Hello, enter BYE to exit");
        //read input and echo it back

        while(running){
            try {
                String fromClient = in.readLine();
                if(fromClient == null || fromClient.trim().equalsIgnoreCase("END")){
                    terminate();
                    break;
                }
                //commandHandler.get(fromClient.trim()).execute();
                out.println(fromClient);
                out.flush();
                log.info("Received from client" + id + fromClient);
            } catch (IOException e) {
                log.error("Error reading string from client" + id, e);
            }
        }
    }
    public void terminate(){
        running = false;
        try {
            this.socket.close();
        } catch (IOException e) {
            log.error("Could not close the socket", e);
        }
    }
}
