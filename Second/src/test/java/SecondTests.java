import org.junit.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.assertEquals;

public class SecondTests {
    @Test
    public void testExampleFromTask() {
        int[] a = {1, 2, 5};
        int[] b = {2, 4, 6};
        List<Integer> expected = Arrays.asList(1, 4, 5, 6);
        assertEquals(expected, SecondTask.symmetricDifference(a, b));
    }

    @Test
    public void testNoCommonElements() {
        int[] a = {1, 3, 5};
        int[] b = {2, 4, 6};
        List<Integer> expected = Arrays.asList(1, 2, 3, 4, 5, 6);
        assertEquals(expected, SecondTask.symmetricDifference(a, b));
    }

    @Test
    public void testAllElementsSame() {
        int[] a = {1, 2, 3};
        int[] b = {1, 2, 3};
        List<Integer> expected = Arrays.asList();
        assertEquals(expected, SecondTask.symmetricDifference(a, b));
    }

    @Test
    public void testFirstArrayEmpty() {
        int[] a = {};
        int[] b = {1, 2, 3};
        List<Integer> expected = Arrays.asList(1, 2, 3);
        assertEquals(expected, SecondTask.symmetricDifference(a, b));
    }

    @Test
    public void testSecondArrayEmpty() {
        int[] a = {4, 5, 6};
        int[] b = {};
        List<Integer> expected = Arrays.asList(4, 5, 6);
        assertEquals(expected, SecondTask.symmetricDifference(a, b));
    }

    @Test
    public void testPartialOverlap() {
        int[] a = {10, 20, 30, 40};
        int[] b = {20, 30, 50};
        List<Integer> expected = Arrays.asList(10, 40, 50);
        assertEquals(expected, SecondTask.symmetricDifference(a, b));
    }
}
