package nl.rug.aoop.messagequeue;

import lombok.Getter;

import java.time.LocalDateTime;
import java.util.SortedMap;
import java.util.TreeMap;

/**
 * Ordered Message queues where messages are prioritisez based on their timestamp.
 */
@Getter
public class OrderedQueue implements MessageQueue {
    private SortedMap<LocalDateTime, Message> queue;

    /**
     * Constructor method.
     */
    public OrderedQueue(){
        this.queue = new TreeMap<>();
    }

    @Override
    public void enqueue(Message message) {
        if (message == null) {
            throw new IllegalArgumentException("Message is null");
        }
        queue.put(message.getTimestamp(), message);
    }
    @Override
    public Message dequeue() {
        if(!queue.isEmpty()){
            LocalDateTime oldestKey = queue.firstKey(); // issues might arrive here
            Message oldestValue = queue.get(oldestKey); // if key doesn't exist does code break?
            queue.remove(oldestKey); // if object is null does code break?
            return oldestValue;
        }
        return null;
    }

    @Override
    public int getSize() {
        return queue.size();
    }
}
