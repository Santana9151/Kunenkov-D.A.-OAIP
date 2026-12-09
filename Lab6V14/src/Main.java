import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);
        System.out.print("Введите действительное число x: ");
        double x = scanner.nextDouble();

        double res = 1.0;

        for (int i = 2; i <= 64; i *= 2) {
            res *= (x - (i - 1)) / (x - i);
        }

        System.out.printf(Locale.US, "Результат: %.6f%n", res);
        scanner.close();
    }
}