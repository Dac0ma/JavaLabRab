import org.junit.Test;

import static org.junit.Assert.assertTrue;

public class ThirdTests {
    @Test
    public void testQueenExampleFromTask() {
        assertTrue(ThirdTask.isValidMove("ферзь", "c3", "f6"));
    }
}
