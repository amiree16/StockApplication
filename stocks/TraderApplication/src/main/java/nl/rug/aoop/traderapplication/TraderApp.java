package nl.rug.aoop.traderapplication;

import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import rug.nl.aoop.stockapplication.Stock.StockExchange;
import rug.nl.aoop.stockapplication.Trader;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Trader app class.
 */

@Getter
@Slf4j
public class TraderApp {
    private StockExchange stockExchange;
    private final ExecutorService service;
    /**
     * constructor method.
     */

    public TraderApp(){
        stockExchange = new StockExchange();
        service = Executors.newCachedThreadPool();
    }

    /**
     * start method.
     */
    public void start(){
        for(Trader trader : stockExchange.getListOfTraders()){
            try{
                TraderBot traderBot = new TraderBot(trader, this);
                service.submit(traderBot); // runs trader bot
                traderBot.update(); // keeps updating traderBot
            }catch (IOException e){
                e.printStackTrace();
            }
        }

    }
}
