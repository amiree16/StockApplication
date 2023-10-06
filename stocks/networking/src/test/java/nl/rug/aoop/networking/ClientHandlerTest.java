package nl.rug.aoop.networking;
import nl.rug.aoop.networking.Client.MessageHandler;
import nl.rug.aoop.networking.command.CommandHandler;
import nl.rug.aoop.networking.Server.ClientHandler;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class ClientHandlerTest {

    private ServerSocket serverSocket;
    private Socket clientSocket;
    private PrintWriter out;
    private BufferedReader in;
    private final int port = 8080;  // You can use any free port number

    @BeforeEach
    public void setUp() throws Exception {
        serverSocket = new ServerSocket(port);
        new Thread(() -> {
            try {
                clientSocket = new Socket("localhost", port);
                out = new PrintWriter(clientSocket.getOutputStream(), true);
                in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();
    }

    @AfterEach
    public void tearDown() throws Exception {
        in.close();
        out.close();
        clientSocket.close();
        serverSocket.close();
    }

    @Test
    public void testClientHandlerInteraction() throws Exception {
        Socket serverSideClientSocket = serverSocket.accept();

        MessageHandler mockMessageHandler = null;  // You can mock this if needed
        CommandHandler mockCommandHandler = null;  // You can mock this if needed

        ClientHandler clientHandler = new ClientHandler(serverSideClientSocket, 1, mockMessageHandler, mockCommandHandler);
        Thread clientHandlerThread = new Thread(clientHandler);
        clientHandlerThread.start();

        // Wait for the ClientHandler's welcome message
        String welcomeMessage = in.readLine();
        assertTrue(welcomeMessage.equals("Hello, enter END to exit"));

        // Send a message from the client and expect an echo back
        out.println("test message");
        String echoedMessage = in.readLine();
        assertTrue(echoedMessage.equals("test message"));

        // End the connection
        out.println("END");
    }
}
