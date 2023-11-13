package nl.rug.aoop.stockapplication;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import rug.nl.aoop.stockapplication.Stock.Stock;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class StockTest {
    private Stock stock;

    @Test
    public void setUp(){
        stock = new Stock();
        assertNotNull(stock);
    }
}
