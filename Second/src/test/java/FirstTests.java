import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class FirstTests {
    @Test
    public void testExampleFromTask() {
        int[] a = {101, 203, 305};
        int[] b = {102, 203, 305};
        assertEquals(2, FirstTask.countCommonElements(a, b));
    }
    @Test
    public void testNoCommonElements() {
        int[] a = {103, 201, 307};
        int[] b = {401, 501, 601};
        assertEquals(0, FirstTask.countCommonElements(a, b));
    }

    @Test
    public void testAllElementsSame() {
        int[] a = {101, 201, 301};
        int[] b = {101, 201, 301};
        assertEquals(3, FirstTask.countCommonElements(a, b));
    }
    @Test
    public void testEmptyArrays() {
        int[] a = {};
        int[] b = {102, 202, 302};
        assertEquals(0, FirstTask.countCommonElements(a, b));
    }

    @Test
    public void testDifferentLengths() {
        int[] a = {103, 201, 307, 405, 501};
        int[] b = {201, 501};
        assertEquals(2, FirstTask.countCommonElements(a, b));
    }
}
