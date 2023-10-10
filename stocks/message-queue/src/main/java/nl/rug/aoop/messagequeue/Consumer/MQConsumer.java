package nl.rug.aoop.messagequeue.Consumer;

import nl.rug.aoop.messagequeue.MessageQueue.Message;

/**
 * MQConsumer interface should be able to poll().
 */
public interface MQConsumer {
    /**
     * poll() method signature.
     * @return message
     */
    Message poll();
}
