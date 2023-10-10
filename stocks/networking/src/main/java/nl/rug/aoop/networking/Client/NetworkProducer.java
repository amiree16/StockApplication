package nl.rug.aoop.networking.Client;
import nl.rug.aoop.messagequeue.MQProducer;
import nl.rug.aoop.messagequeue.Message;
import nl.rug.aoop.messagequeue.ThreadSafeQueue;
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