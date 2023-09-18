package nl.rug.aoop.messagequeue;

/**
 * Producer method
 */
public class Producer implements MQProducer{
    private MessageQueue messageQueue;

    /**
     * Constructor method
     * @param messageQueue
     */
    public Producer(MessageQueue messageQueue) {
        this.messageQueue = messageQueue;
    }

    /**
     * Put method
     * @param message message
     */
    @Override
    public void put(Message message) {
        if(message != null){
            messageQueue.enqueue(message);
        }
    }
}
