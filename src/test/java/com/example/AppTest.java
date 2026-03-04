package com.example;

import org.junit.Test;
import static org.junit.Assert.*;

public class AppTest
{
    @Test
    public void testadd()
    {
        App ob = new App();
        assertEquals(5,ob.add(2, 3));
    }
}
