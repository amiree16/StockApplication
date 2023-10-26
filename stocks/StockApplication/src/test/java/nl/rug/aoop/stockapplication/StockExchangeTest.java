package nl.rug.aoop.stockapplication;

import org.junit.jupiter.api.Test;
import rug.nl.aoop.stockapplication.Stock.StockExchange;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class StockExchangeTest {
    private StockExchange stockExchange;

    @Test
    public void testStockExchange(){
        stockExchange = new StockExchange();
        assertNotNull(stockExchange);
    }

}
