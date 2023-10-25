package nl.rug.aoop.traderapplication;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import nl.rug.aoop.networking.Client.Client;
import rug.nl.aoop.stockapplication.Stock;
import rug.nl.aoop.stockapplication.StockExchange;
import rug.nl.aoop.stockapplication.Trader;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
public class TraderApp {
    private List<Trader> listOfTraders;
    private List<Stock> listOfStocks;
    private List<TraderBot> traderBotList;


    public TraderApp(){
        StockExchange stockExchange = new StockExchange();
        listOfTraders = stockExchange.getListOfTraders();
        listOfStocks = stockExchange.getListOfStocks();
        traderBotList = new ArrayList<>();

        for(Trader trader : listOfTraders){
            try{
                Client client = new Client(new InetSocketAddress("localhost", 6200));
                TraderBot traderBot = new TraderBot(client, trader);
                traderBot.getClient().run();
                traderBotList.add(traderBot);
            }catch (IOException e){
                e.printStackTrace();
            }
        }

    }
    public void start() {
        while(tradersRunning()){
            for(TraderBot bot : traderBotList){
                // generate strategy
                // send strategy as command message through the network producer of the bot
            }
        }
    }

    private boolean tradersRunning(){
        for(TraderBot bot : traderBotList){
            if (bot.getClient().isRunning()) {
                return true;
            }
        }
        return false;
    }
}
