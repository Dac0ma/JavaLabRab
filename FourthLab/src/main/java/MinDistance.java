import java.util.Scanner;

public class MinDistance {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;

        int n = scanner.nextInt();
        int q = scanner.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }

        // Обрабатываем каждый запрос
        for (int i = 0; i < q; i++) {
            int x = scanner.nextInt();
            System.out.println(findMinDistance(arr, x));
        }
        scanner.close();
    }

    // Функция для поиска минимального расстояния
    static int findMinDistance(int[] arr, int x) {
        int left = 0;
        int right = arr.length - 1;

        // Бинарный поиск места, где x мог бы находиться
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == x) {
                return 0; // Нашли точное совпадение, расстояние 0
            } else if (arr[mid] < x) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        // Если точного совпадения нет, left указывает на первый элемент > x,
        // а right — на последний элемент < x.
        // Проверяем расстояния до них (если они существуют в пределах массива).
        int distLeft = (right >= 0) ? Math.abs(arr[right] - x) : Integer.MAX_VALUE;
        int distRight = (left < arr.length) ? Math.abs(arr[left] - x) : Integer.MAX_VALUE;

        return Math.min(distLeft, distRight);
    }
}