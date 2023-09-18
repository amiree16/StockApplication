package nl.rug.aoop.messagequeue;

/**
 * Consumer class
 */
public class Consumer implements MQConsumer{
    private MessageQueue messageQueue;

    /**
     * Constructor method
     * @param messageQueue
     */
    public Consumer(MessageQueue messageQueue) {
        this.messageQueue = messageQueue;
    }

    /**
     * Poll method
     * @return the deleted message from the Queue
     */
    @Override
    public Message poll(){
        return messageQueue.dequeue();
    }
}
