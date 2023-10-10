package nl.rug.aoop.messagequeue.Consumer;

import lombok.Getter;
import nl.rug.aoop.messagequeue.MessageQueue.Message;
import nl.rug.aoop.messagequeue.MessageQueue.MessageQueue;

/**
 * Message Queue Consumer class, where consumer has the ability to poll from a message queue.
 */
@Getter
public class Consumer implements MQConsumer{
    private MessageQueue messageQueue;

    /**
     * Constructor method.
     * @param messageQueue queue
     */
    public Consumer(MessageQueue messageQueue) {
        this.messageQueue = messageQueue;
    }

    /**
     * Poll method.
     * @return the deleted message from the Queue
     */
    @Override
    public Message poll(){
        return messageQueue.dequeue();
    }
}
