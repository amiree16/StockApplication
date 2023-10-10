package nl.rug.aoop.messagequeue.Producer;

import lombok.Getter;
import nl.rug.aoop.messagequeue.MessageQueue.Message;
import nl.rug.aoop.messagequeue.MessageQueue.MessageQueue;

/**
 * Message QueueProducer class, where producer has ability to put messages in a message queue.
 */
@Getter
public class Producer implements MQProducer{
    private MessageQueue messageQueue;
    /**
     * Constructor method.
     * @param messageQueue queue
     */
    public Producer(MessageQueue messageQueue) {
        this.messageQueue = messageQueue;
    }
    /**
     * Put method.
     * @param message message
     */
    @Override
    public void put(Message message) {
        if(message != null){
            messageQueue.enqueue(message);
        }
    }
}
