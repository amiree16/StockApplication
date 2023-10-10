package nl.rug.aoop.messagequeue.MessageQueue;

import lombok.Getter;
import nl.rug.aoop.messagequeue.Message.Message;

import java.util.Comparator;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.Lock;

/**
 * ThreadSafeQueue class.
 */
@Getter
public class ThreadSafeQueue implements MessageQueue {
    //I made both Queue be PriorityBlocking because they should both be thread safe
    //The messages are ordered by the queue because I implement the Comparable interface
    // in the Message Class and have a method that compares them
    private final PriorityBlockingQueue<PriorityBlockingQueue<Message>> queue;
    private final Lock lock = new ReentrantLock();
    // Comparator for the outer PriorityBlockingQueue
    private final Comparator<PriorityBlockingQueue<Message>> innerQueueComparator =
            (q1, q2) -> {
                if (q1.isEmpty() && q2.isEmpty()) {
                    return 0;
                }
                if (q1.isEmpty()) {
                    return -1;
                }
                if (q2.isEmpty()) {
                    return 1;
                }
                return q1.peek().compareTo(q2.peek());
            };

    /**
     * Constructor method.
     */
    public ThreadSafeQueue() {
        this.queue = new PriorityBlockingQueue<>(11, innerQueueComparator);
    }

    @Override
    public void enqueue(Message message) {
        // I found on the internet that with this lock you can ensure that only
        // one thread can access the method at a time
        lock.lock();
        try {
            if (message == null) {
                return;
            }
            // I look for the inner queue with the same Timestamp and add to that one
            for (PriorityBlockingQueue<Message> innerQueue : queue) {
                if (!innerQueue.isEmpty() && innerQueue.peek().getTimestamp().equals(message.getTimestamp())) {
                    innerQueue.add(message);
                    return;
                }
            }
            //If I don't find one, I create a new queue to which I add just like in the ordered queue
            PriorityBlockingQueue<Message> newInnerQueue = new PriorityBlockingQueue<>();
            newInnerQueue.add(message);
            queue.add(newInnerQueue);
        } finally {
            lock.unlock();
        }
    }

    @Override
    public Message dequeue() {
        lock.lock();
        try {
            // Being a priority queue I take the first queue with the highest priority
            PriorityBlockingQueue<Message> topInnerQueue = queue.poll();
            if (topInnerQueue == null) {
                return null;
            }
            //I take the element with the highest priority
            Message message = topInnerQueue.poll();
            //I add the updated inner queue back to the outer queue
            if (!topInnerQueue.isEmpty()) {
                queue.add(topInnerQueue);
            }else{
                queue.remove(topInnerQueue);
            }
            return message;
        } finally {
            lock.unlock();
        }
    }

    @Override
    public int getSize() {
        lock.lock();
        try {
            int totalSize = 0;
            for (PriorityBlockingQueue<Message> innerQueue : queue) {
                totalSize += innerQueue.size();
            }
            return totalSize;
        } finally {
            lock.unlock();
        }
    }
}