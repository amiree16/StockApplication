package nl.rug.aoop.traderapplication.Strategy;

import rug.nl.aoop.stockapplication.Stock;
import rug.nl.aoop.stockapplication.Trader;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * random strategy class.
 */
public class RandomStrategy implements TradeStrategy{
    private List<Stock> stocks;
    private Trader trader;

    /**
     * constructor method.
     * @param stocks stocks
     * @param trader stocks
     */
    public RandomStrategy(List<Stock> stocks, Trader trader){
        this.stocks = stocks;
        this.trader = trader;
    }

    @Override
    public Map<String, Object> generateTradeStrategy(){
        Map<String, Object> randomTradeStrategy = new HashMap<>();

        String command = randomCommand();
        Stock stock = randomStock();
        double amount = randomAmount();
        double limit = 100000; // to be defined later

        // need to check if trader can do this trade or not
        randomTradeStrategy.put("command", command);
        randomTradeStrategy.put("symbol", stock.getSymbol());
        randomTradeStrategy.put("amount", amount);
        randomTradeStrategy.put("limit", limit);

        return randomTradeStrategy;
    }

    private String randomCommand(){
        int order = 1 + (int) (Math.random() * ((2 - 1) - 1));
        if(order == 1){
            return "Buy";
        }else{
            return "Sell";
        }
    }

    private Stock randomStock(){
        int stock = (int) (Math.random() * (stocks.size() - 1));
        return stocks.get(stock);
    }

    private double randomAmount(){
        return Math.random()*(trader.getFunds() - 1);
    }

}
