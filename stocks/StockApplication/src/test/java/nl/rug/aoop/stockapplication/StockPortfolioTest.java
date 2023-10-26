package nl.rug.aoop.stockapplication;

import org.junit.jupiter.api.Test;
import rug.nl.aoop.stockapplication.Stock.StockPortfolio;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class StockPortfolioTest {
    private StockPortfolio stockPortfolio;
    @Test
    public void setUp(){
        stockPortfolio = new StockPortfolio();
        assertNotNull(stockPortfolio);
    }
}
