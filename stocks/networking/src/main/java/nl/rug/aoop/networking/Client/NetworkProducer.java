package nl.rug.aoop.networking.Client;

import nl.rug.aoop.messagequeue.Producer.MQProducer;
import nl.rug.aoop.messagequeue.Message.Message;
import nl.rug.aoop.messagequeue.MessageQueue.ThreadSafeQueue;

/**
 * NetworkProducer class.
 */
public class NetworkProducer implements MQProducer {
    private Client client;
    private ThreadSafeQueue queue;

    /**
     * constructor method.
     * @param client client
     */
    public NetworkProducer(Client client) {
        this.client = client;
        queue = new ThreadSafeQueue();
    }

    @Override
    public void put(Message message) {
        queue.enqueue(message);
    }
}