package nl.rug.aoop.messagequeue;

import java.security.Timestamp;
import java.time.LocalDateTime;
import java.util.SortedMap;
import java.util.TreeMap;

public class OrderedQueue implements MessageQueue {

    private SortedMap<LocalDateTime, Message> queue;

    public OrderedQueue(){
        this.queue = new TreeMap<>();
    }

    @Override
    public void enqueue(Message message) {
        if(message != null){
            queue.put(message.getTimestamp(), message);
        }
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
