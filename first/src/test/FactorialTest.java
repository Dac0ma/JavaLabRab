package test;

import Main.Factorial;
import org.junit.jupiter.api.Test;
import java.math.BigInteger;
import static org.junit.jupiter.api.Assertions.*;

public class FactorialTest {
    @Test
    public void testBaseCase() {
        assertEquals(1, Factorial.factorialLong(0));
        assertEquals(1, Factorial.factorialLong(1));
        assertEquals(BigInteger.ONE, Factorial.factorialBig(0));
        assertEquals(BigInteger.ONE, Factorial.factorialBig(1));
    }

    @Test
    public void testRecursiveCases() {
        assertEquals(120, Factorial.factorialLong(5));
        assertEquals(3628800, Factorial.factorialLong(10));
        assertEquals(BigInteger.valueOf(120), Factorial.factorialBig(5));
    }
    @Test
    public void testNegativeInput() {
        assertThrows(IllegalArgumentException.class, () -> Factorial.factorialLong(-5));
        assertThrows(IllegalArgumentException.class, () -> Factorial.factorialBig(-5));
    }
}
