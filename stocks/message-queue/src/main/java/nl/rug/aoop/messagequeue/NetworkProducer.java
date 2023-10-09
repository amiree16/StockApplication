package nl.rug.aoop.messagequeue;
import nl.rug.aoop.networking.Client;
public class NetworkProducer implements MQProducer{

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
