package nl.rug.aoop.messagequeue;
import lombok.SneakyThrows;
import nl.rug.aoop.messagequeue.Message.Message;
import nl.rug.aoop.messagequeue.MessageQueue.MessageQueue;
import nl.rug.aoop.messagequeue.MessageQueue.ThreadSafeQueue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;
public class ThreadSafeQueueTest {
    MessageQueue queue = null;

    @BeforeEach
    void setUp(){
        queue = new ThreadSafeQueue();
    }

    @Test
    void testThreadSafeQueueConstructor(){
        assertNotNull(queue);
    }

    @Test
    void testThreadSafeEnqueue(){
        Message message1 = new Message("HEADER", "BODY");
        queue.enqueue(message1);
        assertEquals(message1, queue.dequeue());
    }

    @Test
    void testThreadSafeQueueNullMessage(){
        Message message2 = null;
        queue.enqueue(message2);
        assertEquals(0, queue.getSize());
        assertEquals(null, queue.dequeue());
    }

    @Test
    void testOrderedDequeue(){
        Message message3 = new Message("HEADER", "BODY");
        queue.enqueue(message3);
        assertEquals(message3, queue.dequeue());
    }

    @Test
    void testThreadSafeDequeueEmptyQueue(){
        assertNull(queue.dequeue());
    }

    @Test
    void testThreadSafeGetSize(){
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
    void testThreadSafeQueuePriority(){
        Message message1 = new Message("header", "body");
        TimeUnit.SECONDS.sleep(1);
        Message message2 = new Message("header", "body");
        TimeUnit.SECONDS.sleep(1);
        Message message3 = new Message("header", "body");

        queue.enqueue(message3);
        queue.enqueue(message1);
        queue.enqueue(message2);

        assertEquals(message1, queue.dequeue());
        assertEquals(message2, queue.dequeue());
        assertEquals(message3, queue.dequeue());
    }

    @Test
    void testThreadSafety() throws InterruptedException {
        Thread thread1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                queue.enqueue(new Message("Header" + i, "Body" + i));
            }
        });

        Thread thread2 = new Thread(() -> {
            for (int i = 1000; i < 2000; i++) {
                queue.enqueue(new Message("Header" + i, "Body" + i));
            }
        });

        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();

        assertEquals(2000, queue.getSize());
    }
}
