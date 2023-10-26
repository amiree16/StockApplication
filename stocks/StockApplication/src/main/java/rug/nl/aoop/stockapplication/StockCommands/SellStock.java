package rug.nl.aoop.stockapplication.StockCommands;

import nl.rug.aoop.networking.Server.ClientHandler;
import nl.rug.aoop.networking.Server.Server;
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
        String symbol = (String) params.get("symbol");
        double amount = (double) params.get("amount");
        double price = (double) params.get("price");
        int id = (int) params.get("id");

        ClientHandler clientHandler = server.getClientHandlerMap().get(id);
        clientHandler.sendMessages("Your sell order: " + symbol + " " + amount + " " + price);
    }
}