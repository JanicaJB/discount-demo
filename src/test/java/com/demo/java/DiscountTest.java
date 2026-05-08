package com.demo.java;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class DiscountTest {
    Discount ds = new Discount();

    @Test
    public void testLarger() {
        assertEquals(6300, ds.discount(7000));
    }

    @Test
    public void testMiddle() {
        assertEquals(4750, ds.discount(5000));
    }

    @Test
    public void testNoDiscount() {
        assertEquals(1500, ds.discount(1500));
    }
}
