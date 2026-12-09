import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("x = ");
        double x = in.nextDouble();
        System.out.print("y = ");
        int y = in.nextInt();
        System.out.print("a = ");
        double a = in.nextDouble();
        System.out.print("c = ");
        double c = in.nextDouble();
        System.out.print("n = ");
        int n = in.nextInt();
        System.out.print("m = ");
        int m = in.nextInt();

        double F = Math.pow(x + y, n) + (a * fact(y)) / Math.pow(c, m);
        System.out.println("F = " + F);
    }

    static double fact(int k) {
        double res = 1.0;
        for (int i = 1; i <= k; i++) {
            res *= i;
        }
        return res;
    }
}