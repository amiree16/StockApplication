package rug.nl.aoop.stockapplication.Stock;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import lombok.Getter;
import nl.rug.aoop.messagequeue.Message.Message;
import nl.rug.aoop.model.StockDataModel;
import nl.rug.aoop.model.StockExchangeDataModel;
import nl.rug.aoop.model.TraderDataModel;
import nl.rug.aoop.networking.Server.Server;
import nl.rug.aoop.util.YamlLoader;
import rug.nl.aoop.stockapplication.Trader;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * StockExchange class.
 */
@Getter
public class StockExchange implements StockExchangeDataModel {
    private List<Stock> listOfStocks;
    private List<Trader> listOfTraders;
    private List<Message> bids;
    private List<Message> asks;
    private List<Message> history;

    /**
     * constructor method.
     */
    public StockExchange() {
        listOfStocks = new ArrayList<>();
        ObjectMapper mapper = new ObjectMapper(new YAMLFactory());
        mapper.findAndRegisterModules();
        try{
            YamlLoader yamlLoader =
                    new YamlLoader(Path.of("stocks/StockApplication/src/main/resources/stocks.yaml"));
            StockWrapper stockWrapper = yamlLoader.load(StockWrapper.class);
            Map<String, Stock> stockMap = stockWrapper.getStocks();
            if(stockMap != null){
                listOfStocks.addAll(stockMap.values());
            }
        }catch (IOException e) {
            e.printStackTrace();
        }
        listOfTraders = new ArrayList<>();
        try {
            // Read the traders.yaml file into a List of Trader objects
            List<Trader> traders = mapper.readValue(
                    Path.of("stocks/StockApplication/src/main/resources/data/traders.yaml").toFile(),
                    new TypeReference<>() {
                    }
            );
            listOfTraders.addAll(traders); // Add all traders from the file to your list
        } catch (IOException e) {
            e.printStackTrace();
        }
        asks = new ArrayList<>();
        bids = new ArrayList<>();
        history = new ArrayList<>();
    }

    @Override
    public StockDataModel getStockByIndex(int index) {
        return listOfStocks.get(index);
    }

    @Override
    public int getNumberOfStocks() {
        return listOfStocks.size();
    }

    @Override
    public TraderDataModel getTraderByIndex(int index) {
        return listOfTraders.get(index);
    }

    @Override
    public int getNumberOfTraders() {
        return listOfTraders.size();
    }

    public void addBid(Message message){
        bids.add(message);
    }

    public void addAsk(Message message){
        asks.add(message);
    }

    public Message findBuyMatch(Message message){ // finding lowest sell order
        if(bids.isEmpty()){
            return null;
        }
        return message;
    }

    public Message findSellMatch(Message message){ // finding the highest buy order
        if(asks.isEmpty()){
            return null;
        }
        return message;
    }

    public void resolveBuy(Message ask, Message order){

    }

    public void resolveSell(Message bid, Message order){

    }

}
