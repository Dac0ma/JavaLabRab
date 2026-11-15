package test;

import Main.First;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FirstTest {

    @Test
    public void testBaseCase() {
        assertEquals(1, First.power(2, 0));
        assertEquals(1, First.power(-5, 0));
    }

    @Test
    public void testRecursiveCases() {
        assertEquals(8, First.power(2, 3));
        assertEquals(5, First.power(5, 1));
        assertEquals(-8, First.power(-2, 3));
        assertEquals(1024, First.power(2, 10));
    }

    @Test
    public void testNegativeExponent() {
        assertEquals(0, First.power(2, -1));
    }
}
