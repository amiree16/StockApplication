package rug.nl.aoop.stockapplication.StockCommands;

import nl.rug.aoop.networking.Server.ClientHandler;
import nl.rug.aoop.networking.Server.Server;
import rug.nl.aoop.stockapplication.Order.Order;
import rug.nl.aoop.stockapplication.Stock.StockExchange;
import rug.nl.aoop.stockapplication.Transaction.Transaction;

import java.util.Map;

/**
 * Sell Stock class.
 */
public class SellStock extends AbstractStockCommand{
    /**
     * constructor method.
     * @param stockExchange stockExchange
     * @param server server
     */
    public SellStock(StockExchange stockExchange, Server server){
        super(stockExchange, server);
    }

    /**
     * execute command method.
     * @param params params
     */
    @Override
    public void execute(Map<String, Object> params) {
        //System.out.println("SELL COMMAND EXECUTING");
        Order order = (Order) params.get("order");

        Transaction transaction = stockExchange.resolveSell(order);
        ClientHandler clientHandler = server.getClientHandlerMap().get(order.getTraderId());

        if(transaction != null){
            clientHandler.sendMessages(transaction.toJson());
        }else{
            clientHandler.sendMessages(new Transaction(null, null, null, true, true).toJson());
        }
    }
}