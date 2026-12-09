import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите a: ");
        double a = scanner.nextDouble();

        System.out.print("Введите b: ");
        double b = scanner.nextDouble();

        double x;

        // Условный алгоритм
        if (a > b) {
            if (b == 0) {
                System.out.println("Ошибка: деление на ноль (b = 0)");
                return;
            }
            x = a / b + 1;
        } else if (a == b) {
            x = -2;
        } else {
            if (a == 0) {g
                System.out.println("Ошибка: деление на ноль (a = 0)");
                return;
            }
            x = (a - b) / a;
        }

        System.out.println("Результат: X = " + x);
        scanner.close();
    }
}