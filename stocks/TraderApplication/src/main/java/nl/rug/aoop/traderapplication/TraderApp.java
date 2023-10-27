package nl.rug.aoop.traderapplication;

import nl.rug.aoop.messagequeue.Message.Message;
import nl.rug.aoop.networking.Client.Client;
import nl.rug.aoop.traderapplication.Strategy.RandomStrategy;
import nl.rug.aoop.traderapplication.Strategy.TradeStrategy;
import rug.nl.aoop.stockapplication.Stock.Stock;
import rug.nl.aoop.stockapplication.Stock.StockExchange;
import rug.nl.aoop.stockapplication.Transaction.Transaction;
import rug.nl.aoop.stockapplication.Trader;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.util.*;

/**
 * Trader app class.
 */
public class TraderApp {
    private List<TraderBot> traderBotList;
    private StockExchange stockExchange;
    private Random random;

    /**
     * constructor method.
     */
    public TraderApp(){
        stockExchange = new StockExchange();
        traderBotList = new ArrayList<>();
        random = new Random();

        for(Trader trader : stockExchange.getListOfTraders()){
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
     * makeStrategy method.
     * @param trader trader
     * @return strategy
     */
    public Map<String, String> makeStrategy(Trader trader){
        Map<String, String> map = new HashMap<>();
        TradeStrategy strategy = new RandomStrategy(stockExchange.getListOfStocks(), trader);
        Map<String, Object> strategyInfo = strategy.generateTradeStrategy();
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
     * start method.
     */
    public void start(){
        while(true){
            for(TraderBot bot : traderBotList){
                Map<String,String> strategy = makeStrategy(bot.getTrader());
                Message message = new Message(strategy.get("head"), strategy.get("body"));
                bot.getNetworkProducer().put(message);
                String echo = bot.getClient().getLatestMessage();
                while (echo == null) {
                    echo = bot.getClient().getLatestMessage();
                }
                //System.out.println(echo);
                Transaction transaction = Transaction.fromJson(echo);

                stockExchange.updateViaTransaction(transaction); // updates trader stockExchange
            } // print updated stock list + add delay of x seconds

            for(Stock stock : stockExchange.getListOfStocks()){
                System.out.println(stock.getSymbol() + " " + stock.getPrice());
            }

            int delay = random.nextInt(1,5);
            try {
                Thread.sleep(delay*1000);
            }catch (InterruptedException e){
                e.printStackTrace();
            }
        }
    }
}
