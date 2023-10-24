package rug.nl.aoop.stockapplication;

import java.util.List;

public class TradersList {
    private List<Trader> listOfTraders;

    public List<Trader> getListOfTraders() {
        return listOfTraders;
    }

    public void setListOfTraders(List<Trader> listOfTraders) {
        this.listOfTraders = listOfTraders;
    }

    public int size() {
        return listOfTraders.size();
    }

    public Trader get(int index) {
        return listOfTraders.get(index);
    }
    public Trader set(int index, Trader x) {
        return listOfTraders.set(index, x);
    }
}
