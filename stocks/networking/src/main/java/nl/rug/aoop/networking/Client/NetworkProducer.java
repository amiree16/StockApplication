package nl.rug.aoop.networking.Client;

import nl.rug.aoop.messagequeue.Message.Message;
import nl.rug.aoop.messagequeue.Producer.MQProducer;
import nl.rug.aoop.networking.Server.Communicator;

/**
 * NetworkProducer class.
 * This class gets the user input makes it a
 * json with a message header "MqPut" and passes it
 * through to the server.
 */
public class NetworkProducer implements MQProducer {
    private Client client;

    /**
     * constructor method.
     * @param client client
     */
    public NetworkProducer(Client client) {
        this.client = client;
    }

    @Override
    public void put(Message message) {

    }
}