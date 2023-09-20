package nl.rug.aoop.messagequeue;

import lombok.Getter;
import java.time.LocalDateTime;
import java.util.SortedMap;
import java.util.TreeMap;

/**
 * Ordered Message queues where messages are prioritises based on their timestamp.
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
            return;
        }
        queue.put(message.getTimestamp(),message);
    }

    @Override
    public Message dequeue() {
        if(!queue.isEmpty()){
            LocalDateTime oldestKey = queue.firstKey();
            Message oldestValue = queue.get(oldestKey);
            queue.remove(oldestKey);
            return oldestValue;
        }
        return null;
    }

    @Override
    public int getSize() {
        return queue.size();
    }
}
