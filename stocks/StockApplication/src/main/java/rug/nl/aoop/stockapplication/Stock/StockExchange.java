package rug.nl.aoop.stockapplication.Stock;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import lombok.Getter;
import nl.rug.aoop.messagequeue.Message.Message;
import nl.rug.aoop.model.StockDataModel;
import nl.rug.aoop.model.StockExchangeDataModel;
import nl.rug.aoop.model.TraderDataModel;
import nl.rug.aoop.util.YamlLoader;
import rug.nl.aoop.stockapplication.Order.Order;
import rug.nl.aoop.stockapplication.Trader;
import rug.nl.aoop.stockapplication.Transaction.Transaction;

import java.io.IOException;
import java.nio.file.Path;
import java.util.*;

/**
 * StockExchange class.
 */
@Getter
public class StockExchange implements StockExchangeDataModel {
    private List<Stock> listOfStocks;
    private List<Trader> listOfTraders;
    private List<Order> bids;
    private List<Order> asks;
    private List<Order> historySell;
    private List<Order> historyBuy;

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
        historySell = new ArrayList<>();
        historyBuy = new ArrayList<>();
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

    public void AddHistorySell(Order order){
        historySell.add(order);
    }

    public void AddHistoryBuy(Order order){
        historyBuy.add(order);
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

    public Transaction resolveBuy(Order order){
        Order ask = findBuyMatch(order);

        if(ask == null){
            addBid(ask);
            return null;
        }

        for(Stock stock : listOfStocks){
            if(stock.equals(order.getSymbol())){
                stock.setInitialPrice(order.getPrice());
            }
        }

        for(Trader trader : listOfTraders){
            if(listOfTraders.indexOf(trader) == order.getTraderId()){ // updates buyer
                double before = 0;
                if(trader.getStockPortfolio().getOwnedShares().containsKey(order.getSymbol())){
                    before = (double) trader.getStockPortfolio().getOwnedShares().get(order.getSymbol());
                }
                trader.getStockPortfolio().getOwnedShares().put(order.getSymbol(), before + order.getAmount());
            }else if(listOfTraders.indexOf(trader) == ask.getTraderId()){ // updates seller
                double before = (double) trader.getStockPortfolio().getOwnedShares().get(order.getSymbol());
                trader.getStockPortfolio().getOwnedShares().put(order.getSymbol(), before - order.getAmount());
            }
        }

        Order sell = new Order(order.getSymbol(), ask.getPrice(), order.getAmount(), ask.getTraderId());
        boolean partial = false;

        if(ask.getAmount() - order.getAmount() > 0){
            ask.setAmount(ask.getAmount() - order.getAmount());
            partial = true;
        }else{
            asks.remove(ask);
        }

        AddHistoryBuy(order);
        AddHistorySell(sell);

        return new Transaction(sell, order, ask, false, partial);
    }

    public Transaction resolveSell(Order order){
        Order bid = findSellMatch(order);

        if(bid == null){
            addAsk(bid);
            return null;
        }

        for(Stock stock : listOfStocks){
            if(stock.equals(order.getSymbol())){ // update stock price outstanding orders are alwyas the same
                stock.setInitialPrice(order.getPrice());
            }
        }

        for(Trader trader : listOfTraders){
            if(listOfTraders.indexOf(trader) == order.getTraderId()){ // updates portfolio of seller
                double before = (double) trader.getStockPortfolio().getOwnedShares().get(order.getSymbol());
                trader.getStockPortfolio().getOwnedShares().put(order.getSymbol(), before - order.getAmount()); // overrides value
            }else if(listOfTraders.indexOf(trader) == bid.getTraderId()){ // updates portfolio of buyer
                double before = 0;
                if(trader.getStockPortfolio().getOwnedShares().containsKey(order.getSymbol())){
                    before = (double) trader.getStockPortfolio().getOwnedShares().get(order.getSymbol());
                }
                trader.getStockPortfolio().getOwnedShares().put(order.getSymbol(), before + order.getAmount());
            }
        }

        Order buy = new Order(order.getSymbol(), bid.getPrice(), order.getAmount(), bid.getTraderId());
        boolean partial = false;

        if(bid.getAmount() - order.getAmount() > 0){ // buyer match still needs more
            bid.setAmount(bid.getAmount() - order.getAmount());
            partial = true;
        }else{
            bids.remove(bid);
        }

        AddHistorySell(order);
        AddHistoryBuy(buy);

        return new Transaction(order, buy, bid, true, partial);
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

    public void updateViaTransaction(Transaction transaction){
        Order buy = Order.fromJson(transaction.getBuy());
        Order sell = Order.fromJson(transaction.getSell());
        Order extra = Order.fromJson(transaction.getLeftover());

        for(Stock stock : listOfStocks){
            if(stock.getSymbol().equals(buy.getSymbol())){
                stock.setInitialPrice(stock.getPrice());
            }
        }

        Trader seller = listOfTraders.get(sell.getTraderId());
        Trader buyer = listOfTraders.get(buy.getTraderId());

        if(transaction.isSellTransaction()){
            if(transaction.isPartial()){

            }else{

            }
        }else{
            if(transaction.isPartial()){

            }else{

            }
        }

    }

}
