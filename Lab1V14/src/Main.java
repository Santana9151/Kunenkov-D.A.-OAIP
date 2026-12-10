import java.util.Scanner;
import static java.lang.Math.*;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        final double A = 2.0, B = 0.5;
        System.out.print("Введите x=");
        double x = in.nextDouble();
        double y = pow(x, 2) * (pow(atan(A * x + B), 2) - sqrt(abs(pow(x - A, 2) - B)));
        double F = sqrt(abs(A * pow(x, 2) + B + x)) - exp(-A * x) + A * x * log(x + A + 5);
        System.out.printf("При x=%4.3f, Y=%4.2f, F=%4.3f", x, y, F);
    }
}