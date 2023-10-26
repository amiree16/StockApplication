package rug.nl.aoop.stockapplication.Transaction;

import com.google.gson.Gson;
import lombok.Getter;
import rug.nl.aoop.stockapplication.Order.Order;

@Getter
public class Transaction {
    private String sell;
    private String buy;
    private String leftover;
    private boolean sellTransaction;
    private boolean partial;

    public Transaction(Order sell, Order buy, Order leftover, boolean sellTransaction, boolean partial){
        this.sell = (sell == null ? "" :sell.toJson());
        this.buy = (buy == null ? "" :buy.toJson());
        this.leftover = (leftover == null ? "" :leftover.toJson());
        this.sellTransaction = sellTransaction;
        this.partial = partial;
    }

    public String toJson(){
        Gson gson = new Gson();
        return gson.toJson(this);
    }

    public static Transaction fromJson(String json){
        Gson gson = new Gson();
        return gson.fromJson(json, Transaction.class);
    }
}
