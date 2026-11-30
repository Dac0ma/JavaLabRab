import java.util.Scanner;

public class SortedArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;

        int n = scanner.nextInt();
        int q = scanner.nextInt();

        SortedArrayMethods arr = new SortedArrayMethods();
        for (int i = 0; i < n; i++) {
            arr.add(scanner.nextInt());
        }

        for (int i = 0; i < q; i++) {
            String command = scanner.next();
            switch (command) {
                case "ADD":
                    arr.add(scanner.nextInt());
                    break;
                case "CONTAINS":
                    System.out.println(arr.contains(scanner.nextInt()));
                    break;
                case "REMOVE":
                    arr.remove(scanner.nextInt());
                    break;
                case "COUNT_RANGE":
                    int l = scanner.nextInt();
                    int r = scanner.nextInt();
                    System.out.println(arr.countRange(l, r));
                    break;
                case "PRINT":
                    arr.print();
                    break;
            }
        }
        scanner.close();
    }

}

class SortedArrayMethods {
    private int[] data;
    private int size;

    public SortedArrayMethods() {
        this.data = new int[10]; // Начальная емкость
        this.size = 0;
    }

    private int binarySearch(int value) {
        int left = 0, right = size - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (data[mid] == value) return mid;
            if (data[mid] < value) left = mid + 1;
            else right = mid - 1;
        }
        return -(left + 1);
    }

    public void add(int value) {
        if (size == data.length) {
            int[] newData = new int[data.length * 2];
            System.arraycopy(data, 0, newData, 0, size);
            data = newData;
        }
        int index = binarySearch(value);
        if (index >= 0) return;

        int insertPos = -index - 1;
        System.arraycopy(data, insertPos, data, insertPos + 1, size - insertPos);
        data[insertPos] = value;
        size++;
    }

    public boolean contains(int value) {
        return binarySearch(value) >= 0;
    }

    public void remove(int value) {
        int index = binarySearch(value);
        if (index < 0) return;
        System.arraycopy(data, index + 1, data, index, size - index - 1);
        size--;
    }

    public int countRange(int l, int r) {
        int leftIndex = binarySearch(l);
        if (leftIndex < 0) leftIndex = -leftIndex - 1;
        else {
            while (leftIndex > 0 && data[leftIndex - 1] == l) leftIndex--;
        }

        int rightIndex = binarySearch(r);
        if (rightIndex < 0) rightIndex = -rightIndex - 1;
        else {
            while (rightIndex < size - 1 && data[rightIndex + 1] == r) rightIndex++;
            rightIndex++;
        }

        return rightIndex - leftIndex;
    }

    public void print() {
        for (int i = 0; i < size; i++) {
            System.out.print(data[i] + (i == size - 1 ? "" : " "));
        }
        System.out.println();
    }
}