package nl.rug.aoop.messagequeue.Server;

import lombok.extern.slf4j.Slf4j;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
@Slf4j
public class ClientHandler {
    private Socket socket;
    private final BufferedReader in;
    private final PrintWriter out;
    private int id;
    private boolean running = false;
    public ClientHandler(Socket socket, int id) throws IOException {
        this.socket = socket;
        this.id = id;
        in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        out = new PrintWriter(socket.getOutputStream());
    }

    public void run(){
        running = true;
        //write output to the user
        out.println("Hello, enter BYE to exit");
        //read input and echo it back

        while(running){
            try {
                String fromClient = in.readLine();
                if(fromClient == null || fromClient.trim().equalsIgnoreCase("BYE")){
                    terminate();
                    break;
                }
                //commandMap.get(fromClient.trim()).execute();
                out.println(fromClient);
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
