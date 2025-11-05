import services.ArrayService;
import services.MathService;
import services.StringService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        MathService mathService = new MathService();
        StringService stringService = new StringService();
        ArrayService arrayService = new ArrayService();

        while (true) {
            System.out.println("Выберите программу:");
            System.out.println("1 - Сравнение, сложение, вычитание, деление и умножение двух целых чисел");
            System.out.println("2 - Сравнение двух строк на идентичность");
            System.out.println("3 - Показать четные числа массива - {1,2,3,4,5,6,7,8,9,10}");
            System.out.println("0 - Завершить");

            Scanner scanner = new Scanner(System.in);

            int choice = scanner.nextInt();

            if (choice == 1) {
                System.out.println("Вы выбрали 1 - Сравнение, сложение, вычитание, деление и умножение двух целых чисел");
                mathService.process(scanner);
            } else if (choice == 2) {
                System.out.println("Вы выбрали 2 - Сравнение двух строк на идентичность");
                stringService.process(scanner);
            } else if (choice == 3) {
                System.out.println("Вы выбрали 3 - Показать четные числа массива - {1,2,3,4,5,6,7,8,9,10}");
                arrayService.printEven();
            } else if (choice == 0) {
                System.out.println("Пока!");
                return;
            } else {
                System.out.println("Ошибка! Повторите попытку");
            }
            System.out.println("------------------------------------------");
        }
    }
}