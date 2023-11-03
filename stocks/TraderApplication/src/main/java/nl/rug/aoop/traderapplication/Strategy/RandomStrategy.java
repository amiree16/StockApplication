package nl.rug.aoop.traderapplication.Strategy;

import rug.nl.aoop.stockapplication.Stock.Stock;
import rug.nl.aoop.stockapplication.Trader;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/**
 * random strategy class.
 */
public class RandomStrategy implements TradeStrategy{
    private List<Stock> stocks;
    private Trader trader;
    private Random random;

    /**
     * constructor method.
     * @param stocks stocks
     * @param trader stocks
     */
    public RandomStrategy(List<Stock> stocks, Trader trader){
        this.stocks = stocks;
        this.trader = trader;
        this.random = new Random();
    }

    @Override
    public Map<String, Object> generateTradeStrategy(){
        Map<String, Object> randomTradeStrategy = new HashMap<>();

        String command = randomCommand();
        Stock stock = randomStock(command);
        double price = randomPrice(command, stock.getPrice());
        double amount = randomAmount(stock, command, price);

        randomTradeStrategy.put("command", command);
        randomTradeStrategy.put("symbol", stock.getSymbol());
        randomTradeStrategy.put("amount", amount);
        randomTradeStrategy.put("price", price); // price at which last sold or bought for

        return randomTradeStrategy;
    }

    private String randomCommand(){ // take into consideration if stock portfolio is empty
        if(trader.getStockPortfolio().isEmpty()){
            return "Buy";
        }else{
            boolean order = random.nextBoolean();
            return (order ? "Buy" : "Sell");
        }
    }

    private Stock randomStock(String command){ // take into consideration if Sell then need to have stock
        int stock = random.nextInt(0, stocks.size());
        while(command.equals("Sell") && !trader.getStockPortfolio().haveStock(stocks.get(stock).getSymbol())){
            stock = random.nextInt(0, stocks.size());
        }
        return stocks.get(stock);
    }

    private double randomAmount(Stock stock, String command, double price){
        double amount = random.nextDouble(trader.getFunds() / price);
        // take into consideration if Sell then need to have enough stock

        double has = 0;
        if(trader.getStockPortfolio().getOwnedShares().containsKey(stock.getSymbol())){
            has = Double.valueOf(String.valueOf(trader.getStockPortfolio().getOwnedShares().get(stock.getSymbol())));
        }
        while (command.equals("Sell") && (amount > has) ){
            amount = random.nextDouble(trader.getFunds() / stock.getPrice());
        }

        return amount;
    }

    private double randomPrice(String command, double price){
        double percentage = random.nextDouble(0.5,1);
        if(command.equals("Buy")){
            return price*(1+percentage);
        }else{
            return  price*(percentage);
        }
    }

}
