package com.upb.lab7_wad;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class Lab7Test {
    @Test
    void testAddition() {
        int result = 2 + 3;
        assertEquals(5, result);
    }

    @Test
    void environment() {
        assertEquals("ABC", System.getenv("MY_SECRET_KEY"));
    }
}
