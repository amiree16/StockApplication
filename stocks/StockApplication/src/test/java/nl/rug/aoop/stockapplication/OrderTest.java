package nl.rug.aoop.stockapplication;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import rug.nl.aoop.stockapplication.Order.Order;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class OrderTest {
    private Order order;

    @BeforeEach
    public void setUp(){
        order = new Order("symbol", 10.0, 32.0, 5);
    }

    @Test
    public void TestConstructor(){
        assertNotNull(order);
    }

    @Test
    public void getSymbolTest(){
        assertEquals("symbol", order.getSymbol());
    }

    @Test
    public void getPriceTest(){
        assertEquals(10.0, order.getPrice());
    }

    @Test
    public void getAmountTest(){
        assertEquals(32.0, order.getAmount());
    }

    @Test
    public void getTraderIdTest(){
        assertEquals(5, order.getTraderId());
    }
}
