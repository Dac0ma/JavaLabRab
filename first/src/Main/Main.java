package Main;

public class Main {
    static First first = new First();
    static Second second = new Second();
    static Third third = new Third();
    static Factorial factorial = new Factorial();
    public static void main(String[] args) {
        System.out.println("Факториал: ");
        factorial.output();
        System.out.println("Первое задание:");
        first.output();
        System.out.println("Второе задание:");
        second.output();
        System.out.println("Третье задание:");
        third.output();
    }
}