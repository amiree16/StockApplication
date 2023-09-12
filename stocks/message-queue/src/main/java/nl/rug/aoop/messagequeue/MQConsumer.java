package nl.rug.aoop.messagequeue;

/**
 * MQCOnsumer interface should be able to poll().
 */
public interface MQConsumer {
    /**
     * poll() method signature.
     * @return message
     */
    Message poll();
}
