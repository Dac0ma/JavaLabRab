import java.util.Scanner;

public class Intervals {

    static class Interval {
        int l, r;
        public Interval(int l, int r) {
            this.l = l;
            this.r = r;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextInt()) return;
        int n = scanner.nextInt();
        Interval[] intervals = new Interval[n];

        for (int i = 0; i < n; i++) {
            int l = scanner.nextInt();
            int r = scanner.nextInt();
            intervals[i] = new Interval(l, r);
        }

        quickSortIntervals(intervals, 0, n - 1);

        java.util.ArrayList<Interval> merged = new java.util.ArrayList<>();

        for (Interval current : intervals) {
            if (merged.isEmpty() || merged.get(merged.size() - 1).r < current.l) {
                merged.add(current);
            } else {
                Interval last = merged.get(merged.size() - 1);
                last.r = Math.max(last.r, current.r);
            }
        }

        System.out.println(merged.size());
        for (Interval inv : merged) {
            System.out.println(inv.l + " " + inv.r);
        }

        scanner.close();
    }

    public static void quickSortIntervals(Interval[] arr, int left, int right) {
        if (left >= right) return;

        int pivotL = arr[left + (right - left) / 2].l;
        int i = left, j = right;

        while (i <= j) {
            while (arr[i].l < pivotL) i++;
            while (arr[j].l > pivotL) j--;
            if (i <= j) {
                Interval temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                i++;
                j--;
            }
        }

        if (left < j) quickSortIntervals(arr, left, j);
        if (i < right) quickSortIntervals(arr, i, right);
    }
}