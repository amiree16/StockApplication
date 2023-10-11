package nl.rug.aoop.networking;

import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import nl.rug.aoop.networking.Client.Client;
import nl.rug.aoop.networking.Client.MessageHandler;
import nl.rug.aoop.networking.Server.Communicator;
import org.awaitility.core.ConditionTimeoutException;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.*;
import java.time.Duration;

import static org.awaitility.Awaitility.await;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Slf4j

public class ClientTest {
    private BufferedReader serverIn;
    private PrintWriter serverOut;
    private boolean serverStarted = false;
    private int serverPort;
    private void startTempServer(int port){ // server not starting
        new Thread ( () -> {
            try{
                ServerSocket serverSocket = new ServerSocket(port);
                serverPort = serverSocket.getLocalPort();
                serverStarted = true;
                Socket socket = serverSocket.accept();
                serverIn = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                serverOut = new PrintWriter(socket.getOutputStream(), true);
                log.info("Server started");
            } catch (Exception e) {
                log.error("Cloud not start server", e);
            }
        }).start();
        await().atMost(Duration.ofSeconds(1)).until(() -> serverStarted);
    }

    private Boolean serverStarted() {
        return true;
    }

    @Test
    public void testConstructorWithRunningServer() throws IOException {
        startTempServer(0);
        InetSocketAddress address = new InetSocketAddress("localhost", serverPort);
        MessageHandler mockHandler = Mockito.mock(MessageHandler.class);
        Client client = new Client(address, mockHandler);
        assertTrue(client.isConnected());
        log.info("here");
    }

    @Test
    public void testConstructorWithoutRunningServer() throws IOException{
        /*
        boolean cantconnect = false;
        try{
            InetSocketAddress address = new InetSocketAddress("localhost", serverPort);
            MessageHandler mockHandler = Mockito.mock(MessageHandler.class);
            Client client = new Client(address, mockHandler);
            assertTrue(!client.isConnected());
        }catch (BindException e){
            cantconnect = true;
        }
       assertTrue(cantconnect);
         */
    }
    @Test
    public void testConstructorInvalidPort(){
        boolean invalidPort = false;
        try {
            startTempServer(100000);
        }catch(IllegalArgumentException | ConditionTimeoutException e){
            invalidPort = true;
        }
        assertTrue(invalidPort);
    }


    @Test
    public void testConstructorInvalidHost(){
        boolean invalidHost = false;
        try{
            Socket socket = new Socket("nonexistent.xys", 80);
        }catch(UnknownHostException e){
            invalidHost = true;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        assertTrue(invalidHost);
    }
    @Test
    public void testRunReadSingleMessage() throws IOException{
        startTempServer(0);
        InetSocketAddress address = new InetSocketAddress("localhost", serverPort);
        MessageHandler mockHandler = Mockito.mock(MessageHandler.class);

        Client client = new Client(address, mockHandler);
        Thread thread = new Thread(client);
        thread.start();

        await().atMost(Duration.ofSeconds(1)).until(() -> client.isRunning());
        assertTrue(client.isRunning());
        assertTrue(client.isConnected());

        String message = "hello";
        serverOut.println(message);
        //Mockito.verify(mockHandler).handleMessage(message, client);
        thread.interrupt();
    }

}
