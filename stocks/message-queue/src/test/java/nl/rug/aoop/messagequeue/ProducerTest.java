package nl.rug.aoop.messagequeue;

import nl.rug.aoop.messagequeue.MessageQueue.Message;
import nl.rug.aoop.messagequeue.MessageQueue.MessageQueue;
import nl.rug.aoop.messagequeue.Producer.Producer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ProducerTest {
    private MessageQueue messageQueue;
    private Producer producer;
    private Message message;

    @BeforeEach
    public void setUp() {
        messageQueue = Mockito.mock(MessageQueue.class);
        producer = new Producer(messageQueue);
        message = new Message("header", "body");
    }

    @Test
    public void producerConstructorTest(){
        assertEquals(messageQueue, producer.getMessageQueue());
    }


    @Test
    public void putTest() {
        producer.put(message);
        Mockito.verify(messageQueue).enqueue(message);
    }
}

