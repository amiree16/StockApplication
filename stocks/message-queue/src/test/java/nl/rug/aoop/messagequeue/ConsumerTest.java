package nl.rug.aoop.messagequeue;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class ConsumerTest {

    private MessageQueue messageQueue;
    private Consumer consumer;
    private Message message;

    @BeforeEach
    public void setUp() {
        messageQueue = Mockito.mock(MessageQueue.class);
        consumer = new Consumer(messageQueue);
        message = new Message("RUG", "You have not been accepted");
        Mockito.when(messageQueue.dequeue()).thenReturn(message);
    }

    @Test
    public void testPoll() {
        consumer.poll();
        Mockito.verify(messageQueue).dequeue();
    }

    @Test
    public void testPollNullQueue() {
        Consumer nullConsumer = new Consumer(null);
        assertDoesNotThrow(() -> nullConsumer.poll());
    }
}

