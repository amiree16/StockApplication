package nl.rug.aoop.traderapplication;

import lombok.Getter;
import nl.rug.aoop.messagequeue.Producer.NetworkProducer;
import nl.rug.aoop.networking.Client.Client;
import rug.nl.aoop.stockapplication.Trader;

/**
 * trader bot class.
 */
@Getter
public class TraderBot{
    private String name;
    private Client client;
    private Trader trader;
    private NetworkProducer networkProducer;

    /**
     * constructor method.
     * @param client client
     * @param trader trader
     */
    public TraderBot(Client client, Trader trader) {
        this.client = client;
        this.trader = trader;
        this.name = trader.getName();
        this.networkProducer = new NetworkProducer(client);
    }

}
