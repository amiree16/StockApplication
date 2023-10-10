package nl.rug.aoop.messagequeue.Producer;
import nl.rug.aoop.messagequeue.Producer.MQProducer;
import nl.rug.aoop.messagequeue.MessageQueue.Message;
import nl.rug.aoop.messagequeue.MessageQueue.ThreadSafeQueue;
import nl.rug.aoop.networking.Client.Client;

public class NetworkProducer implements MQProducer {

    private Client client;
    private ThreadSafeQueue queue;

    public NetworkProducer(Client client) {
        this.client = client;
        queue = new ThreadSafeQueue();
    }
    @Override
    public void put(Message message) {
        queue.enqueue(message);
    }
}