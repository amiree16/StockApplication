package nl.rug.aoop.networking;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;

@Slf4j

public class ClientTest {
    private BufferedReader serverIn;
    private PrintWriter serverOut;
    private void startTempServer(){
        new Thread ( () -> {
            try{
                ServerSocket serverSocket = new ServerSocket(0);
                Socket socket = serverSocket.accept();
                serverIn = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                serverOut = new PrintWriter(socket.getOutputStream(), true);
            } catch (Exception e) {
                log.error("Cloud nost start server", e);
            }

        }).start();

    }
    @Test
    public void testConstructorWithRunningServer(){
        startTempServer();
        InetSocketAddress address = new InetSocketAddress("localhost", serverPort);
        Client client = new Client(address, null);
        log.info("here");
    }

    @Test
    public void testConstructorWithoutRunningServer(){

    }

}
