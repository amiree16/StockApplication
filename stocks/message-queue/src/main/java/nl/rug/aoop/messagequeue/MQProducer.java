package nl.rug.aoop.messagequeue;

/**
 * MQProducer interface should  be able to put().
 */
public interface MQProducer {
    /**
     * put method signature.
     * @param message message
     *                this is an additioanl messge
     */
    void put(Message message);

}
