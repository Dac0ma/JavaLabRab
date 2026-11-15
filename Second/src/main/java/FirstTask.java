public class FirstTask {
    public static int countCommonElements(int[] schedule1, int[] schedule2) {
        int count = 0;
        int i = 0, j = 0;
        while (i < schedule1.length && j < schedule2.length) {
            if (schedule1[i] == schedule2[j]) {
                count++;
                i++;
                j++;
            } else if (schedule1[i] < schedule2[j]) {
                i++;
            } else {
                j++;
            }
        }
        return count;
    }
}
