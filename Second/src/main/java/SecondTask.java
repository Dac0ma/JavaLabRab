import java.util.ArrayList;
import java.util.List;

public class SecondTask {
    public static List<Integer> symmetricDifference(int[] shop1, int[] shop2) {
        List<Integer> result = new ArrayList<>();
        int i = 0, j = 0;
        while (i < shop1.length && j < shop2.length) {
            if (shop1[i] == shop2[j]) {
                i++;
                j++;
            } else if (shop1[i] < shop2[j]) {
                result.add(shop1[i]);
                i++;
            } else {
                result.add(shop2[j]);
                j++;
            }
        }
        while (i < shop1.length) {
            result.add(shop1[i]);
            i++;
        }
        while (j < shop2.length) {
            result.add(shop2[j]);
            j++;
        }
        return result;
    }
}
