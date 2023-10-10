package nl.rug.aoop.messagequeue.MessageQueue;

/**
 * MessageQueue interface with basic queue function signatures.
 */
public interface MessageQueue {
    /**
     * enqueue method.
     * @param message message
     */
    void enqueue(Message message);

    /**
     * dequeue method.
     * @return message
     */
    Message dequeue();

    /**
     * getSize method.
     * @return size
     */
    int getSize();
}
