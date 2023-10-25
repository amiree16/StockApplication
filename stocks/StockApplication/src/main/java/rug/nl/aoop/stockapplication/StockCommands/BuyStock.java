package rug.nl.aoop.stockapplication.StockCommands;

import nl.rug.aoop.messagequeue.Message.Message;
import nl.rug.aoop.messagequeue.MessageQueue.ThreadSafeQueue;
import rug.nl.aoop.stockapplication.Stock;
import rug.nl.aoop.stockapplication.Trader;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;

/**
 * BuyStock class.
 */
public class BuyStock extends AbstractStockCommand {
    /**
     * Constructor method.
     */
    public BuyStock(List<Trader> traderList,List<Stock> stockList) {
        super(traderList,stockList);
    }

    /**
     * execute command method.
     *
     * @param params params
     */
    @Override
    public void execute(Map<String, Object> params) {
        System.out.println("COMMAND BEING FOUND");
        /*
        String stockSymbol = (String) params.get("symbol");
        double amount = (double) params.get("amount");
        double limit = (double) params.get("limit");
        Integer id = (Integer) params.get("id");
        //String trader = (String) params.get("trader");
        ThreadSafeQueue queue = (ThreadSafeQueue) params.get("queue");
        int countIterations = queue.getSize();
        while(countIterations != 0){
            Message message = queue.dequeue();
            if(message.getHeader().equals("Sell")){
                //We need to break apart the message body of the message again
                //We will find a trader that matches our order
                //The trader will be updated by sending via the network all the new information about the stocks he owns
                //The id that we have here as a parameter is not the id of the trader, is the id of the client handler
                //That s how we will send the information on the correct Thread to the right Trader
                //We also need to implement the logic explained in the assignment to resolve the buys and sells
                String[] parts = message.getBody().split(" ");
                String symbol = parts[0];
                double amount2 = Integer.parseInt(parts[1]);
                double limit2 = Integer.parseInt(parts[2]);
                Integer id2 = Integer.parseInt(parts[3]);
                Map<String, Object> params2 = new HashMap<>();
                params.put("head", message.getHeader());
                params.put("symbol", symbol);
                params.put("amount", amount);
                params.put("limit", limit);
                params.put("queue", queue);
                params.put("id", id);

                if(stockSymbol == symbol){
                    for(Stock stock : stockList){
                        if(stock.getName() == symbol && stock.getPrice() < limit){
                            double aux = amount;
                            amount = amount2 + amount;
                            amount2 = amount2 - amount;

                        }
                    }
                }
            }
            queue.enqueue(message);
            countIterations--;
        }

         */
    }
}