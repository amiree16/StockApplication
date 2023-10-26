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
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * StockExchange class.
 */
@Getter
public class StockExchange implements StockExchangeDataModel {
    private List<Stock> listOfStocks;
    private List<Trader> listOfTraders;
    private List<Order> bids;
    private List<Order> asks;
    private List<Order> history;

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

    public void addBid(Order order){
        bids.add(order);
    }

    public void addAsk(Order order){
        asks.add(order);
    }

    public Order findBuyMatch(Order order){ // finding lowest sell order with the amount we want or more
        if(bids.isEmpty()){
            return null;
        }

        Order cheapestSell = null;
        double cheapest = Integer.MAX_VALUE;

        for(Order ask : asks){
            if(order.getSymbol().equals(ask.getSymbol())){
                if(order.getAmount() <= ask.getAmount()){
                    if(order.getPrice() >= ask.getPrice()){
                        if (cheapest > ask.getPrice()){
                            cheapestSell = ask;
                        }
                    }
                }
            }

        }
        return cheapestSell;
    }

    public Order findSellMatch(Order order){ // finding the highest buy order
        if(asks.isEmpty()){
            return null;
        }

        Order mostExpensiveBid = null;
        double mostExpensive = 0;

        for(Order bid : bids){
            if(order.getSymbol().equals(bid.getSymbol())){
                if(order.getAmount() >= bid.getAmount()){
                    if(order.getPrice() <= bid.getPrice()){
                        if (mostExpensive < bid.getPrice()){
                            mostExpensiveBid = bid;
                        }
                    }
                }
            }

        }
        return mostExpensiveBid;
    }

    public void resolveBuy(Message order){
        Order ask = findBuyMatch(toOrder(order));

        if(ask == null){
            addBid(ask);
        }


    }

    public void resolveSell(Message order){
        Order bid = findSellMatch(toOrder(order));

        if(bid == null){
            addAsk(bid);
        }


    }

    public Order toOrder(Message message){

        String[] parts = message.getBody().split(" ");

        // error with parsing doubles
        String symbol = parts[0];
        double amount = Double.valueOf(parts[1]);
        double price = Double.valueOf(parts[2]);
        int id = Integer.valueOf(parts[3]);

        Order order = new Order(symbol, price, amount, id);

        return order;
    }

}
