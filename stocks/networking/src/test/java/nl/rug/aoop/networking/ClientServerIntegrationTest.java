package nl.rug.aoop.networking;

import nl.rug.aoop.networking.Client.Client;
import nl.rug.aoop.networking.Client.MessageHandler;
import nl.rug.aoop.networking.Server.Server;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.time.Duration;

import static org.awaitility.Awaitility.await;

public class ClientServerIntegrationTest {
    @Test
    public void testIntegration() throws IOException {
        MessageHandler messageHandler = Mockito.mock(MessageHandler.class);
        Server server = new Server(0, messageHandler);
        new Thread(server).start();
        await().atMost(Duration.ofSeconds(5)).until(() -> server.isRunning());

        Client client = new Client(new InetSocketAddress("localhost", server.getPort()));

        new Thread(client).start();
        await().atMost(Duration.ofSeconds(5)).until(() -> client.isRunning());
    }
}
