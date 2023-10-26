module StockApplication {
    exports rug.nl.aoop.stockapplication;
    requires static lombok;
    requires networking;
    requires command;
    requires messagequeue;
    requires stock.market.ui;
    requires com.fasterxml.jackson.core;
    requires com.fasterxml.jackson.databind;
    requires com.fasterxml.jackson.dataformat.yaml;
    requires util;
    requires org.slf4j;
    opens rug.nl.aoop.stockapplication to com.fasterxml.jackson.databind;
    exports rug.nl.aoop.stockapplication.Stock;
    opens rug.nl.aoop.stockapplication.Stock to com.fasterxml.jackson.databind;
    requires com.google.gson;
    opens rug.nl.aoop.stockapplication.Transaction to com.google.gson;
    opens rug.nl.aoop.stockapplication.Order to com.google.gson;
    exports rug.nl.aoop.stockapplication.Transaction;
    exports rug.nl.aoop.stockapplication.Order;
}