package services;

import java.util.Scanner;

public class MathService {
    public void process(Scanner scanner) {
        int a;
        int b;

        System.out.println("Введите первое целое число");
        if (scanner.hasNextInt()) {
            a = scanner.nextInt();

        } else {
            System.out.println("Ошибка! Введено не целое число! Перезапустите программу!");
            return;
        }

        System.out.println("Введите второе целое число");
        if (scanner.hasNextInt()) {
            b = scanner.nextInt();

        } else {
            System.out.println("Ошибка! Введено не целое число! Перезапустите программу!");
            return;
        }

        System.out.println("Результат:");
        printComparison(a, b);
        printMathOperations(a,b);
    }

    private static void printComparison(int a, int b) {
        if (a > b) System.out.println(a + " > " + b);
        if (a < b) System.out.println(a + " < " + b);
        if (a == b) System.out.println(a + " = " + b);
    }

    private static void printMathOperations(int a, int b){
        System.out.println(a + " + " + b + " = " + (a + b));
        System.out.println(a + " - " + b + " = " + (a - b));
        System.out.println(a + " * " + b + " = " + (a * b));
        if (b != 0) {
            System.out.println(a + " / " + b + " = " + (a / b));
        } else {
            System.out.println(a + " / " + b + " - нельзя делить на ноль!");
        }

    }
}
