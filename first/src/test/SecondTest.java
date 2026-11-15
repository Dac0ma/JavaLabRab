package test;

import Main.Second;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SecondTest {

    @Test
    public void testBaseCase() {
        assertEquals(7, Second.signal(7, 100, 0));
        assertEquals(12, Second.signal(12, -3, 0));
    }

    @Test
    public void testRecursiveCases() {
        assertEquals(0, Second.signal(12, -3, 4));
        assertEquals(11, Second.signal(5, 2, 3));
    }
}
