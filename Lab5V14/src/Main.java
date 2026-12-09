import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        double A = -2.0;
        double B = 2.0;
        double H = 0.2;
        double x = A;
        double Y;

        System.out.println("     x     |      Y");
        System.out.println("-----------+-----------");

        while (x <= B + 1e-9) {
            if (Math.abs(x) > 1e-9 && Math.abs(Math.sin(x)) > 1e-9) {
                Y = (x * x * Math.log(Math.abs(x))) / Math.sin(x);
                System.out.printf("%9.2f  | %9.4f%n", x, Y);
            } else {
                System.out.printf("%9.2f  | не опр.%n", x);
            }
            x = x + H;
        }
    }
}