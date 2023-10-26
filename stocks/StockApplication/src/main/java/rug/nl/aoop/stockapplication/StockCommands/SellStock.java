package rug.nl.aoop.stockapplication.StockCommands;

import nl.rug.aoop.networking.Server.ClientHandler;
import nl.rug.aoop.networking.Server.Server;
import rug.nl.aoop.stockapplication.Stock.Order;
import rug.nl.aoop.stockapplication.Stock.Stock;
import rug.nl.aoop.stockapplication.Stock.StockExchange;
import rug.nl.aoop.stockapplication.Trader;

import java.util.List;
import java.util.Map;

/**
 * Sell Stock class.
 */
public class SellStock extends AbstractStockCommand{
    /**
     * constructor method.
     * @param stockExchange stockExchange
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
        System.out.println("SELL COMMAND EXECUTING");
        Order order = (Order) params.get("order");

        stockExchange.resolveSell(order);

        ClientHandler clientHandler = server.getClientHandlerMap().get(order.getTraderId());
        clientHandler.sendMessages("Your sell order: " + order.getSymbol() + " " + order.getAmount() + " " + order.getPrice() + " " + order.getTraderId());
    }
}