package nl.rug.aoop.traderapplication;

import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import nl.rug.aoop.messagequeue.Message.Message;
import nl.rug.aoop.messagequeue.Producer.NetworkProducer;
import nl.rug.aoop.networking.Client.Client;
import nl.rug.aoop.traderapplication.Strategy.RandomStrategy;
import nl.rug.aoop.traderapplication.Strategy.TradeStrategy;
import rug.nl.aoop.stockapplication.Trader;
import rug.nl.aoop.stockapplication.Transaction.Transaction;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/**
 * trader bot class.
 */

@Getter
@Slf4j
public class TraderBot implements Runnable{
    private final  String name;
    private final Client client;
    private final Trader trader;
    private final NetworkProducer networkProducer;
    private final TraderApp traderApp;
    private final TradeStrategy tradeStrategy;

    /**
     * constructor method.
     * @param trader trader
     * @param traderApp traderApp
     */
    public TraderBot(Trader trader, TraderApp traderApp) throws IOException {
        this.client = new Client(new InetSocketAddress("localhost", 6200));;
        this.trader = trader;
        this.name = trader.getName();
        this.networkProducer = new NetworkProducer(client);
        this.traderApp = traderApp;
        this.tradeStrategy = new RandomStrategy(traderApp.getStockExchange().getListOfStocks(), this.trader);
    }

    /**
     * makeStrategy method.
     * @return strategy
     */
    public Map<String, String> makeStrategy(){
        Map<String, String> map = new HashMap<>();
        Map<String, Object> strategyInfo = tradeStrategy.generateTradeStrategy();
        String head = (String) strategyInfo.get("command");
        String symbol = (String) strategyInfo.get("symbol");
        double amount = (double) strategyInfo.get("amount");
        double price = (double) strategyInfo.get("price");
        String body = symbol + " " + price + " " + amount;
        map.put("body", body);
        map.put("head", head);
        return map;
    }

    /**
     * run method.
     */
    @Override
    public void run(){
        Random random = new Random();
        while(client.isConnected()){
            Map<String,String> strategy = makeStrategy();
            Message message = new Message(strategy.get("head"), strategy.get("body"));
            networkProducer.put(message);
            log.info("Strategy : " + "["+trader.getId()+"]"+strategy.toString());

            int delay = random.nextInt(1,5);
            try {
                Thread.sleep(delay*1000);
            }catch (InterruptedException e){
                e.printStackTrace();
            }
        }
    }

    /**
     * update method.
     */
    public void update(){
        Thread updateThread = new Thread(() -> {
            while(client.isConnected()){
                try {
                    String fromServer = client.getIn().readLine();
                    if (fromServer != null) {
                        log.info("Server sent: " + fromServer);
                        log.info( "(" +" Update trader - "+ trader.getId() + " )" + fromServer);
                        Transaction transaction = Transaction.fromJson(fromServer);
                        traderApp.getStockExchange().updateViaTransaction(transaction);
                    }
                } catch (IOException | NullPointerException e) {
                    log.error("Error reading message from server", e);
                }
            }
        });
        updateThread.start();
    }
}
