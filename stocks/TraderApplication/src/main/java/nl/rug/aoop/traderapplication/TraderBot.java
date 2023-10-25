package nl.rug.aoop.traderapplication;

import lombok.Getter;
import nl.rug.aoop.messagequeue.Producer.NetworkProducer;
import nl.rug.aoop.networking.Client.Client;
import rug.nl.aoop.stockapplication.Stock;
import rug.nl.aoop.stockapplication.StockPortfolio;
import rug.nl.aoop.stockapplication.Trader;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Getter
public class TraderBot{
    private String name;
    private Client client;
    private Trader trader;
    private NetworkProducer networkProducer;
    public TraderBot(Client client, Trader trader) {
        this.client = client;
        this.trader = trader;
        this.name = trader.getName();
        this.networkProducer = new NetworkProducer(client);
    }

}
