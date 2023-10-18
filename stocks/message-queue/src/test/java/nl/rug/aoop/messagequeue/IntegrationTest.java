package nl.rug.aoop.messagequeue;

import lombok.extern.slf4j.Slf4j;
import nl.rug.aoop.command.CommandHandler;
import nl.rug.aoop.messagequeue.Message.Message;
import nl.rug.aoop.messagequeue.MessageQueue.ThreadSafeQueue;
import nl.rug.aoop.messagequeue.Producer.MqPutCommand;
import nl.rug.aoop.messagequeue.Producer.NetworkProducer;
import nl.rug.aoop.networking.Client.Client;
import nl.rug.aoop.networking.Client.MessageHandler;
import nl.rug.aoop.networking.Client.MessageLogger;
import nl.rug.aoop.networking.Server.Server;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.time.Duration;

import static org.awaitility.Awaitility.await;

@Slf4j
class ClientServerIntegrationTest {
    @Test
    public void testIntegrate() {
        ThreadSafeQueue messageQueue = new ThreadSafeQueue();
        CommandHandler commandHandler = new CommandHandler();
        Thread serverThread = startServer(commandHandler);

        sleep(1000);

        Client client1 = createClient("Client1", commandHandler);

        NetworkProducer producer = new NetworkProducer(client1);
        Message message = new Message("MqPut", "Test Body");
        producer.put(message);

        sleep(1000);

        printMessageQueueStatus(messageQueue, message.getBody());

        stopServer(serverThread);
    }

    private static CommandHandler setupCommandHandler(ThreadSafeQueue messageQueue) {
        CommandHandler commandHandler = new CommandHandler();
        MqPutCommand mqPutCommand = new MqPutCommand(messageQueue);
        commandHandler.registerCommand("MqPut", mqPutCommand);
        return commandHandler;
    }

    private static Thread startServer(CommandHandler commandHandler) {
        Thread serverThread = new Thread(() -> {
            try {
                Server server = new Server(6200, new HandleCommand(commandHandler));
                server.run();
            } catch (IOException e) {
                log.error("Could not run the server.");
            }
        });
        serverThread.start();
        return serverThread;
    }

    private static Client createClient(String clientName, CommandHandler commandHandler) {
        Client client = null;
        try {
            client = new Client(new InetSocketAddress("localhost", 6200), (message, responder) -> {
                System.out.println(clientName + " received: " + message);
            });
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return client;
    }

    private static void sleep(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            log.error("Thread sleep interrupted.");
        }
    }

    private static void printMessageQueueStatus(ThreadSafeMessageQueue messageQueue, String expectedBody) {
        log.info("Message Queue Size: " + messageQueue.getSize());
        assertEquals(1, messageQueue.getSize());

        String fromQueueBody = messageQueue.dequeue().getBody();
        log.info("Message Dequeued: " + fromQueueBody);
        assertEquals(expectedBody, fromQueueBody);

        log.info("Message Queue Size after Dequeue: " + messageQueue.getSize());
        assertEquals(0, messageQueue.getSize());
    }

    private static void stopServer(Thread serverThread) {
        serverThread.interrupt();
        log.info("Server Stopped.");
    }
}
