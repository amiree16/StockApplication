package nl.rug.aoop.messagequeue.MessageQueue;

import lombok.Getter;
import nl.rug.aoop.messagequeue.Message.Message;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

/**
 * Ordered Message queues where messages are prioritises based on their timestamp.
 */
@Getter
public class OrderedQueue implements MessageQueue {
    private SortedMap<LocalDateTime, UnorderedQueue> queue;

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
        if(queue.containsKey(message.getTimestamp())){
            queue.get(message.getTimestamp()).enqueue(message);
        }else{
            queue.put(message.getTimestamp(), new UnorderedQueue());
            queue.get(message.getTimestamp()).enqueue(message);
        }
    }

    @Override
    public Message dequeue() {
        if(!queue.isEmpty()){
            Message deq = (queue.get(queue.firstKey())).dequeue();
            if(queue.get(queue.firstKey()).getSize() == 0){
                queue.remove(queue.firstKey());
            }
            return deq;
        }
        return null;
    }

    @Override
    public int getSize() {
        int count = 0;
        if(queue.size() > 0){
            for(Map.Entry<LocalDateTime, UnorderedQueue> entry : queue.entrySet()){
                if(entry.getValue().getSize() > 0){
                    count += entry.getValue().getSize();
                }
            }
        }
        return count;
    }
}
