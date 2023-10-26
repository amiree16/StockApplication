package nl.rug.aoop.traderapplication;

import nl.rug.aoop.messagequeue.Message.Message;
import nl.rug.aoop.networking.Client.Client;
import nl.rug.aoop.traderapplication.Strategy.RandomStrategy;
import nl.rug.aoop.traderapplication.Strategy.TradeStrategy;
import rug.nl.aoop.stockapplication.Stock.Stock;
import rug.nl.aoop.stockapplication.Stock.StockExchange;
import rug.nl.aoop.stockapplication.Trader;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
 * Trader app class.
 */
public class TraderApp {
    private List<Trader> listOfTraders;
    private List<Stock> listOfStocks;
    private List<TraderBot> traderBotList;

    /**
     * constructor method.
     */
    public TraderApp(){
        StockExchange stockExchange = new StockExchange();
        listOfTraders = stockExchange.getListOfTraders();
        listOfStocks = stockExchange.getListOfStocks();
        traderBotList = new ArrayList<>();

        for(Trader trader : listOfTraders){
            try{
                Client client = new Client(new InetSocketAddress("localhost", 6200));
                TraderBot traderBot = new TraderBot(client, trader);
                traderBotList.add(traderBot);
            }catch (IOException e){
                e.printStackTrace();
            }
        }

    }

    /**
     * start method.
     */
    public void start(){
        while(true){
            for(TraderBot bot : traderBotList){

                TradeStrategy strategy = new RandomStrategy(listOfStocks, bot.getTrader());
                Map<String, Object> strategyInfo = strategy.generateTradeStrategy();

                String head = (String) strategyInfo.get("command");
                String symbol = (String) strategyInfo.get("symbol");
                double amount = (double) strategyInfo.get("amount");
                double price = (double) strategyInfo.get("price");

                String body = symbol + " " + price + " " + amount;


                //String body = listOfStocks.get(0).getSymbol() + " " + listOfStocks.get(0).getPrice() + " " + 100.0;

                Message message = new Message("Buy", body);

                System.out.println(message);
                //bot.getNetworkProducer().put(message);
                bot.getNetworkProducer().put(message);
                System.out.println(bot.getClient().getLatestMessage());

            }
            // add delay of x seconds
        }
    }
}
