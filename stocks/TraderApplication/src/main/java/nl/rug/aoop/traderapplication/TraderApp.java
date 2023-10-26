package nl.rug.aoop.traderapplication;

import nl.rug.aoop.messagequeue.Message.Message;
import nl.rug.aoop.networking.Client.Client;
import rug.nl.aoop.stockapplication.Order.Order;
import rug.nl.aoop.stockapplication.Stock.StockExchange;
import rug.nl.aoop.stockapplication.Transaction.Transaction;
import rug.nl.aoop.stockapplication.Trader;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.List;

/**
 * Trader app class.
 */
public class TraderApp {
    private List<TraderBot> traderBotList;

    private StockExchange stockExchange;

    /**
     * constructor method.
     */
    public TraderApp(){
        stockExchange = new StockExchange();
        traderBotList = new ArrayList<>();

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
     * start method.
     */
    public void start(){
        while(true){
            for(TraderBot bot : traderBotList){

                /*
                TradeStrategy strategy = new RandomStrategy(listOfStocks, bot.getTrader());
                Map<String, Object> strategyInfo = strategy.generateTradeStrategy();

                String head = (String) strategyInfo.get("command");
                String symbol = (String) strategyInfo.get("symbol");
                double amount = (double) strategyInfo.get("amount");
                double price = (double) strategyInfo.get("price");

                String body = symbol + " " + price + " " + amount;
                */

                String body = stockExchange.getListOfStocks().get(0).getSymbol() + " " + stockExchange.getListOfStocks().get(0).getPrice() + " " + 100.0;

                Message message = new Message("Buy", body);

                bot.getNetworkProducer().put(message);

                String echo = bot.getClient().getLatestMessage();

                while (echo == null) {
                    echo = bot.getClient().getLatestMessage();
                }
                System.out.println(echo);

                Transaction transaction = Transaction.fromJson(echo);
                /*
                if(transaction.getBuy() != null){
                    stockExchange.updateViaTransaction(transaction); // updates trader stockExchange

                }
                 */
            }
            // print updated stock list
            // add delay of x seconds
            break;
        }
    }
}
