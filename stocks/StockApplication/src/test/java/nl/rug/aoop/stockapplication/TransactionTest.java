package nl.rug.aoop.stockapplication;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import rug.nl.aoop.stockapplication.Transaction.Transaction;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;


public class TransactionTest {
    private Transaction transaction;

    @BeforeEach
    public void setUp(){
        transaction = new Transaction(null, null, null, false, false);
    }

    @Test
    public void ConstructorTest(){
        assertNotNull(transaction);
    }

    @Test
    public void getSellTest(){
        assertEquals("", transaction.getSell());
    }

    @Test
    public void getBuyTest(){
        assertEquals("", transaction.getBuy());
    }

    @Test
    public void getLeftOverTest(){
        assertEquals("", transaction.getLeftover());
    }

}
