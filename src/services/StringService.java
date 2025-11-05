package services;

import java.util.Scanner;

public class StringService {
    public void process(Scanner scanner) {


        System.out.println("Введите первую строку");
        scanner.nextLine();
        String a = scanner.nextLine();

        System.out.println("Введите вторую строку");
        String b = scanner.nextLine();

        System.out.println("Результат:");
        printComparison(a, b);
    }

    private static void printComparison(String a, String b) {
        if (a.equals(b)) {
            System.out.println("Первая строка: '" + a + "'");
            System.out.println("Вторая строка: '" + b + "'");
            System.out.println("Строки идентичны");
        } else {
            System.out.println("Первая строка: '" + a + "'");
            System.out.println("Вторая строка: '" + b + "'");
            System.out.println("Строки не одинаковые");
        }

    }
}
