package nl.rug.aoop.messagequeue.Producer;

import nl.rug.aoop.messagequeue.MessageQueue.Message;

/**
 * MQProducer interface should  be able to put().
 */
public interface MQProducer {
    /**
     * put method signature.
     * @param message message
     */
    void put(Message message);

}
