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
        ObjectMapper mapper = new ObjectMapper(new YAMLFactory()).findAndRegisterModules();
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
            List<Trader> traders = mapper.readValue(// Read the traders.yaml file into a List of Trader objects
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

    /**
     * adds bid to bids.
     * @param order bid
     */
    public void addBid(Order order){
        bids.add(order);
    }

    /**
     * adds ask to asks.
     * @param order ask
     */
    public void addAsk(Order order){
        asks.add(order);
    }

    /**
     * Adds resolved sell to history sell.
     * @param order sell
     */
    public void addHistorySell(Order order){
        historySell.add(order);
    }

    /**
     * Adds resolved buy to history buy.
     * @param order buy
     */
    public void addHistoryBuy(Order order){
        historyBuy.add(order);
    }

    /**
     * findest lowest sell in asks with amount wanted for transaction.
     * @param order buy
     * @return match
     */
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

    /**
     * findest highest buy match to buy.
     * @param order sell
     * @return buy
     */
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

    /**
     * update stock method.
     * @param symbol symbol
     * @param price price
     */
    public void updateStock(String symbol, double price){
        for(Stock stock : listOfStocks){
            if(stock.equals(symbol)){ // update stock price outstanding orders are always the same
                stock.setInitialPrice(price);
            }
        }
    }

    /**
     * updateTraders buy transaction.
     * @param order order
     * @param ask ask
     */
    public void updateTraderBuy(Order order, Order ask){
        for(Trader trader : listOfTraders){
            if(listOfTraders.indexOf(trader) == order.getTraderId()){ // updates buyer
                double before = 0;
                if(trader.getStockPortfolio().getOwnedShares().containsKey(order.getSymbol())){
                    before = (double) trader.getStockPortfolio().getOwnedShares().get(order.getSymbol());
                }
                trader.getStockPortfolio().getOwnedShares().put(order.getSymbol(), before + order.getAmount());
                // update trader funds
                double buyerFunds = trader.getFunds();
                buyerFunds -= order.getAmount()*order.getPrice();
                trader.setFunds(buyerFunds);

            }else if(listOfTraders.indexOf(trader) == ask.getTraderId()){ // updates seller
                double before = (double) trader.getStockPortfolio().getOwnedShares().get(order.getSymbol());
                trader.getStockPortfolio().getOwnedShares().put(order.getSymbol(), before - order.getAmount());
                // update trader funds
                double sellerFunds = trader.getFunds();
                sellerFunds += order.getAmount()*order.getPrice();
                trader.setFunds(sellerFunds);
            }
        }
    }

    /**
     * resolves buy commands based on order.
     * @param order buys
     * @return transaction
     */
    public Transaction resolveBuy(Order order){
        Order ask = findBuyMatch(order);
        if(ask == null){
            addBid(order);
            return new Transaction(null, null, order, false, true);
        }
        updateStock(order.getSymbol(), ask.getPrice());
        updateTraderBuy(order, ask);
        Order sell = new Order(order.getSymbol(), ask.getPrice(), order.getAmount(), ask.getTraderId());
        boolean partial = false;
        if(ask.getAmount() - order.getAmount() > 0){
            ask.setAmount(ask.getAmount() - order.getAmount());
            partial = true;
        }else{
            asks.remove(ask);
        }
        addHistoryBuy(order);
        addHistorySell(sell);
        return new Transaction(sell, order, ask, false, partial);
    }

    /**
     * updates traders' portfolios of a transaction.
     * @param order order
     * @param bid bid
     */
    public void updateTradersSell(Order order, Order bid){
        for(Trader trader : listOfTraders){
            if(listOfTraders.indexOf(trader) == order.getTraderId()){ // updates portfolio of seller
                double before = (double) trader.getStockPortfolio().getOwnedShares().get(order.getSymbol());
                trader.getStockPortfolio().getOwnedShares().
                        put(order.getSymbol(), before - order.getAmount());
                // update trader funds
                double sellerFunds = trader.getFunds();
                sellerFunds += order.getAmount()*order.getPrice();
                trader.setFunds(sellerFunds);
            }else if(listOfTraders.indexOf(trader) == bid.getTraderId()){ // updates portfolio of buyer
                double before = 0;
                if(trader.getStockPortfolio().getOwnedShares().containsKey(order.getSymbol())){
                    before = (double) trader.getStockPortfolio().getOwnedShares().get(order.getSymbol());
                }
                trader.getStockPortfolio().getOwnedShares().put(order.getSymbol(), before + order.getAmount());
                // update trader funds
                double buyerFunds = trader.getFunds();
                buyerFunds -= order.getAmount()*order.getPrice();
                trader.setFunds(buyerFunds);
            }
        }
    }

    /**
     * resolves sell command based on order.
     * @param order sell
     * @return transaction
     */
    public Transaction resolveSell(Order order){
        Order bid = findSellMatch(order);
        if(bid == null){
            addAsk(order);
            return new Transaction(null, null, order, true, true);
        }
        updateStock(order.getSymbol(), bid.getPrice());
        updateTradersSell(order, bid);

        Order buy = new Order(order.getSymbol(), bid.getPrice(), order.getAmount(), bid.getTraderId());
        boolean partial = false;
        if(bid.getAmount() - order.getAmount() > 0){ // buyer match still needs more
            bid.setAmount(bid.getAmount() - order.getAmount());
            partial = true;
        }else{
            bids.remove(bid);
        }
        addHistorySell(order);
        addHistoryBuy(buy);
        return new Transaction(order, buy, bid, true, partial);
    }

    /**
     * Converts a message to an order.
     * @param message message
     * @return order
     */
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

    /**
     * updates the stockexchange based on a transaction.
     * @param transaction transacion
     */
    public void updateViaTransaction(Transaction transaction){
        Order buy = Order.fromJson(transaction.getBuy());
        Order sell = Order.fromJson(transaction.getSell());
        Order extra = Order.fromJson(transaction.getLeftover());
        if(extra != null){ // no transaction
            if(transaction.isPartial()){
                if(transaction.isSellTransaction()){
                    addBid(extra);
                }else{
                    addAsk(extra);
                }
            }
            if(buy == null && sell == null){
                return;
            }
        }
        updateStock(buy.getSymbol(), buy.getPrice());
        Trader seller = listOfTraders.get(sell.getTraderId()), buyer = listOfTraders.get(buy.getTraderId());;
        double previousSeller = (double) seller.getStockPortfolio().getOwnedShares().get(sell.getSymbol());
        seller.getStockPortfolio().getOwnedShares().put(sell.getSymbol(), previousSeller - sell.getAmount());
        double beforeSell = seller.getFunds(),  previousBuyer = 0;
        seller.setFunds(beforeSell + (buy.getAmount()* buy.getPrice()));
        if(buyer.getStockPortfolio().getOwnedShares().get(sell.getSymbol()) != null){
            previousBuyer = (double) buyer.getStockPortfolio().getOwnedShares().get(sell.getSymbol());
        }// check if is not 0 -> null
        buyer.getStockPortfolio().getOwnedShares().put(sell.getSymbol(), previousBuyer + sell.getAmount());
        buyer.setFunds(beforeSell + (buy.getAmount()* buy.getPrice()));
        addHistoryBuy(buy);
        addHistorySell(sell);
    }
}
