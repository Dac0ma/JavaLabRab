package Main;

public class First {
    public static int power(int base, int exponent) {
        if (exponent < 0) {
            System.out.println("Ошибка: Отрицательный показатель");
            return 0;
        }
        if (exponent == 0) {
            return 1;
        }
        return base * power(base, exponent - 1);

    }

    static void output() {
        System.out.println(power(2, 0));
        System.out.println(power(2, 3));
        System.out.println(power(5, 1));
        System.out.println(power(-2, 3));

        System.out.println(power(2, -1));
    }
}
