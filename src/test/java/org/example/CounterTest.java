package org.example;
import org.junit.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CounterTest {
    @Test
    public void purchaseTest(){
        Counter c=new Counter();
        assertFalse(c.purchased_fruits(new Apple()));
        assertTrue(c.purchased_fruits(new Banana()));
    }

}