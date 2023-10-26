package rug.nl.aoop.stockapplication.Order;

import com.google.gson.Gson;
import lombok.Getter;

/**
 * order class.
 */
@Getter
public class Order {
    private String symbol;
    private double price;
    private double amount;
    private int traderId;

    /**
     * constructor method.
     * @param symbol symbol
     * @param price price
     * @param amount amount
     * @param traderId tradeId
     */
    public Order(String symbol, double price, double amount, int traderId){
        this.symbol = symbol;
        this.price = price;
        this.amount = amount;
        this.traderId = traderId;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    /**
     * toJson method.
     * @return json
     */
    public String toJson(){
        Gson gson = new Gson();
        return gson.toJson(this);
    }

    /**
     * fromJson method.
     * @param string json
     * @return order
     */
    public static Order fromJson(String string){
        Gson gson = new Gson();
        return gson.fromJson(string, Order.class);
    }
}
