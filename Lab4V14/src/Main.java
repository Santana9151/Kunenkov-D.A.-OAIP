import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in).useLocale(Locale.US);
        System.out.print("x = ");
        double x = in.nextDouble();

        double S = 0;
        int k = 1;

        while (k <= 9) {
            S = S + Math.sin(k * x) / (k + 2);
            k = k + 1;
        }

        System.out.printf("При x = %.2f, S = %.3f%n", x, S);
        in.close();
    }
}