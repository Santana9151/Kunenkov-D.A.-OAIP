import java.util.Scanner;
import static java.lang.Math.*;

public class Main {
    public static void main(String[] args) {
        // Константы по варианту 14
        double a = 2.0;
        double b = 0.5;

        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите значение x (например, 4 или 1): ");
        double x = scanner.nextDouble();

        // Формула 1: Y = x^2 * ( arctg(ax + b)^2 - sqrt( |(x - a)^2 - b| ) )
        double arctgPart = atan(a * x + b);
        double sqrtPartY = sqrt(abs(pow(x - a, 2) - b));
        double y = pow(x, 2) * (pow(arctgPart, 2) - sqrtPartY);

        // Формула 2: F = sqrt(ax^2 + b + x) - e^(-a+x) + ax * ln(x + a + 5)
        double term1 = sqrt(a * pow(x, 2) + b + x);
        double term2 = exp(-a + x);
        double term3 = (a * x) * log(x + a + 5);
        double f = term1 - term2 + term3;

        // Вывод результатов
        System.out.println("\n--- Результаты ---");
        System.out.println("При x = " + x);
        System.out.println("Y = " + y);
        System.out.println("F = " + f);

        scanner.close();
    }
}