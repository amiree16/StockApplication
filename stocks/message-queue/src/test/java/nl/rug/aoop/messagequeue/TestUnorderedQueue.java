package nl.rug.aoop.messagequeue;

import nl.rug.aoop.messagequeue.MessageQueue.Message;
import nl.rug.aoop.messagequeue.MessageQueue.MessageQueue;
import nl.rug.aoop.messagequeue.MessageQueue.UnorderedQueue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestUnorderedQueue {
    MessageQueue queue = null;

    @BeforeEach
    void setUp() {
        queue = new UnorderedQueue();
    }

    @Test
    void testQueueConstructor() {
        assertNotNull(queue);
        assertEquals(0, queue.getSize());
    }
    @Test
    void testUnorderedEnqueue(){
        Message message1 = new Message("header", "message");
        queue.enqueue(message1);
        assertEquals(message1, queue.dequeue());
    }

    @Test
    void testUnorderedEnqueueNullMessage(){
        Message message2 = null;
        queue.enqueue(message2);
        assertEquals(0, queue.getSize());
        assertEquals(null, queue.dequeue());
    }

    @Test
    void testUnorderedDequeue() {
        Message message1 = new Message("header", "message");
        queue.enqueue(message1);
        assertEquals(message1, queue.dequeue());
    }

    @Test
    void testUnorderedDequeueEmptyQueue(){
        assertNull(queue.dequeue());
    }

    @Test
    void testGetSize() {
        Message message1 = new Message("header", "body");
        Message message2 = new Message("header", "body");
        Message message3 = new Message("header", "body");

        assertEquals(0, queue.getSize());

        queue.enqueue(message3);
        queue.enqueue(message1);
        queue.enqueue(message2);

        assertEquals(3, queue.getSize());

        Message message = queue.dequeue();
        assertEquals(2, queue.getSize());
        message = queue.dequeue();
        assertEquals(1, queue.getSize());
        message = queue.dequeue();
        assertEquals(0, queue.getSize());
    }

    @Test
    void testUnorderedQueuePriority() {
        Message message1 = new Message("header", "body");
        Message message2 = new Message("header", "body");
        Message message3 = new Message("header", "body");

        queue.enqueue(message3);
        queue.enqueue(message1);
        queue.enqueue(message2);

        assertEquals(message3, queue.dequeue());
        assertEquals(message1, queue.dequeue());
        assertEquals(message2, queue.dequeue());
    }

}

