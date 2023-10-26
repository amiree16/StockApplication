package nl.rug.aoop.stockapplication;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import rug.nl.aoop.stockapplication.Trader;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class TraderTest {
    private Trader trader;

    @BeforeEach
    public void setUp(){
        trader = new Trader();
    }

    @Test
    public void constructorTest(){
        assertNotNull(trader);
    }

    @Test
    public void setFundsTest(){
        trader.setFunds(10);
        assertEquals(10, trader.getFunds());
    }

}
