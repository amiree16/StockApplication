package rug.nl.aoop.stockapplication.Order;

import com.google.gson.Gson;
import lombok.Getter;

@Getter
public class Order {
    private String symbol;
    private double price;
    private double amount;
    private int traderId;

    public Order(String symbol, double price, double amount, int traderId){
        this.symbol = symbol;
        this.price = price;
        this.amount = amount;
        this.traderId = traderId;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String toJson(){
        Gson gson = new Gson();
        return gson.toJson(this);
    }

    public static Order fromJson(String string){
        Gson gson = new Gson();
        return gson.fromJson(string, Order.class);
    }
}
