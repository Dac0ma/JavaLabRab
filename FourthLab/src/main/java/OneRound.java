import java.util.Scanner;

public class OneRound {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;

        int n = scanner.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }

        int maxElement = arr[0];
        for (int i = 1; i < n; i++) {
            if (arr[i] > maxElement) {
                maxElement = arr[i];
            }
        }

        int maxPos = -1;
        for (int i = 0; i < n; i++) {
            if (arr[i] == maxElement) {
                maxPos = i;
                break;
            }
        }

        // Если максимум уже в конце, выводим 0 раундов (или 1, в зависимости от трактовки)
        if (maxPos == n - 1) {
            System.out.println("Максимум уже в конце, раундов: 0");
            printArray(arr);
            return;
        }

        int round = 0;
        boolean maxAtEnd = false;

        // Выполняем раунды (проходы), пока максимум не окажется в конце
        while (!maxAtEnd) {
            round++;
            // Один проход слева направо
            for (int j = 0; j < n - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }

            System.out.print("Раунд " + round + ": ");
            printArray(arr);

            // Проверяем, оказался ли максимум в конце
            if (arr[n - 1] == maxElement) {
                maxAtEnd = true;
            }
        }

        System.out.println("Максимум оказался в конце после раунда: " + round);
    }

    static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + (i == arr.length - 1 ? "" : " "));
        }
        System.out.println();
    }
}