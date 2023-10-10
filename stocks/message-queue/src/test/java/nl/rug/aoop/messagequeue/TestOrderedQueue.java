package nl.rug.aoop.messagequeue;

import lombok.SneakyThrows;
import nl.rug.aoop.messagequeue.Message.Message;
import nl.rug.aoop.messagequeue.MessageQueue.MessageQueue;
import nl.rug.aoop.messagequeue.MessageQueue.OrderedQueue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

public class TestOrderedQueue {

    MessageQueue queue = null;

    @BeforeEach
    void setUp() {
        queue = new OrderedQueue();
    }

    @Test
    void testQueueConstructor() {
        assertNotNull(queue);
    }

    @Test
    void testOrderedEnqueue() {
        Message message1 = new Message("header", "body");
        queue.enqueue(message1);
        assertEquals(message1, queue.dequeue());
    }

    @Test
    void TestOrderedQueueNullMessage(){
        Message message4 = null;
        queue.enqueue(message4);
        assertEquals(0, queue.getSize());
        assertEquals(null, queue.dequeue());
    }

    @Test
    void testOrderedDequeue() {
        Message message1 = new Message("header", "messgae");
        queue.enqueue(message1);
        assertEquals(message1, queue.dequeue());
    }

    @Test
    void testOrderedDequeueEmptyQueue(){
        assertNull(queue.dequeue());
    }

    @Test
    void testGetSize() { // error
        Message message1 = new Message("header", "body");
        Message message2 = new Message("header", "body");
        Message message3 = new Message("header", "body");

        queue.enqueue(message3);
        queue.enqueue(message1);
        queue.enqueue(message2);

        assertEquals(3, queue.getSize());
        queue.dequeue();
        assertEquals(2, queue.getSize());
        queue.dequeue();
        assertEquals(1, queue.getSize());
        queue.dequeue();
        assertEquals(0, queue.getSize());
    }

    @SneakyThrows
    @Test
    void testOrderedQueuePriority(){ // issue
        Message message1 = new Message("header", "body");
        TimeUnit.SECONDS.sleep(1);
        Message message2 = new Message("header", "body");
        TimeUnit.SECONDS.sleep(1);
        Message message3 = new Message("header", "body");

        queue.enqueue(message3);
        queue.enqueue(message1);
        queue.enqueue(message2);

        assertEquals(message1, queue.dequeue()); // issue here
        assertEquals(message2, queue.dequeue());
        assertEquals(message3, queue.dequeue());
    }
}

