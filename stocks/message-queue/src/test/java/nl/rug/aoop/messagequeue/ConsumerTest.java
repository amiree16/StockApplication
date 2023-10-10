package nl.rug.aoop.messagequeue;

import static org.junit.jupiter.api.Assertions.*;

import nl.rug.aoop.messagequeue.Consumer.Consumer;
import nl.rug.aoop.messagequeue.MessageQueue.Message;
import nl.rug.aoop.messagequeue.MessageQueue.MessageQueue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class ConsumerTest {

    private MessageQueue messageQueue;
    private Consumer consumer;
    private Message message;

    @BeforeEach
    public void setUp() {
        message = new Message("header", "message");
        messageQueue = Mockito.mock(MessageQueue.class);
        consumer = new Consumer(messageQueue);
        Mockito.when(messageQueue.dequeue()).thenReturn(message);
    }

    @Test
    public void consumerConstructorTest(){
        assertEquals(messageQueue, consumer.getMessageQueue());
    }

    @Test
    public void pollTest() {
        consumer.poll();
        Mockito.verify(messageQueue).dequeue();
    }
}

