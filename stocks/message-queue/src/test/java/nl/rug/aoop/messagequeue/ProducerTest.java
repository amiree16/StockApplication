package nl.rug.aoop.messagequeue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class ProducerTest {
    private MessageQueue messageQueue;
    private Producer producer;
    private Message message;

    @BeforeEach
    public void setUp() {
        messageQueue = Mockito.mock(MessageQueue.class);
        producer = new Producer(messageQueue);
        message = new Message("RUG", "You have been accepted");
    }

    @Test
    public void testPut() {

        producer.put(message);


        Mockito.verify(messageQueue).enqueue(message);
    }
}

