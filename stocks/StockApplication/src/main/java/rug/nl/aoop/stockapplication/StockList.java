package rug.nl.aoop.stockapplication;

import java.util.List;

public class StockList {
    private List<Stock> listOfStocks;

    public List<Stock> getListOfStocks() {
        return listOfStocks;
    }

    public void setListOfStocks(List<Stock> listOfStocks) {
        this.listOfStocks = listOfStocks;
    }

    public int size() {
        return listOfStocks.size();
    }
}
