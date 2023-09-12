package nl.rug.aoop.messagequeue;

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
