package org.example;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import nl.rug.aoop.messagequeue.Consumer.MQConsumer;
import nl.rug.aoop.messagequeue.Message.Message;
import nl.rug.aoop.model.StockDataModel;
import nl.rug.aoop.model.StockExchangeDataModel;
import nl.rug.aoop.model.TraderDataModel;
import nl.rug.aoop.util.YamlLoader;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class StockExchangeInitializer implements StockExchangeDataModel, MQConsumer {
    private List<Stock> listOfStocks;

    public StockExchangeInitializer() {
        listOfStocks = new ArrayList<>();
        ObjectMapper mapper = new ObjectMapper(new YAMLFactory());
        mapper.findAndRegisterModules();
        try{
            YamlLoader yamlLoader = new YamlLoader(Path.of("C:\\Users\\Amir\\Desktop\\2023_Team_064\\stocks\\StockApplication\\src\\main\\resources\\stocks.yaml"));
            StockWrapper stockWrapper = yamlLoader.load(StockWrapper.class);
            Map<String, Stock> stockMap = stockWrapper.getStocks();
            if(stockMap != null){
                listOfStocks.addAll(stockMap.values());
            }
        }catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public StockDataModel getStockByIndex(int index) {
        return listOfStocks.get(index);
    }

    @Override
    public int getNumberOfStocks() {
        return listOfStocks.size();
    }

    @Override
    public TraderDataModel getTraderByIndex(int index) {
        return null;
    }

    @Override
    public int getNumberOfTraders() {
        return 0;
    }

    @Override
    public Message poll() {
        return null;
    }


}
