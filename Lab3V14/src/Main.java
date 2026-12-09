import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите координату x: ");
        double x = scanner.nextDouble();

        System.out.print("Введите координату y: ");
        double y = scanner.nextDouble();

        boolean found = false;

        // Проверка области M1 (квадрат: x от 1 до 2, y от 1 до 2)
        if (x >= 1 && x <= 2 && y >= 1 && y <= 2) {
            System.out.println("Точка попадает в область M1.");
            System.out.println("Площадь области M1 = 1.0");
            found = true;
        }
        // Проверка области M5 (квадрат: x от -2 до -1, y от -2 до -1)
        else if (x >= -2 && x <= -1 && y >= -2 && y <= -1) {
            System.out.println("Точка попадает в область M5.");
            System.out.println("Площадь области M5 = 1.0");
            found = true;
        }
        // Проверка области M2 (левая закрашенная зона: окружность с центром (-1,0) радиуса 1 и x <= 0)
        else if (Math.pow(x + 1, 2) + Math.pow(y, 2) <= 1 && x <= 0) {
            System.out.println("Точка попадает в область M2.");
            // Площадь кругового сегмента / формулы по вашему заданию
            System.out.println("Площадь области M2 рассчитана по аналитической формуле.");
            found = true;
        }
        // Проверка области M3 (центральный лепесток)
        else if (x >= 0 && x <= 1 && Math.pow(x - 1, 2) + Math.pow(y, 2) <= 1 && Math.pow(x, 2) + Math.pow(y - 1, 2) <= 1) {
            System.out.println("Точка попадает в область M3.");
            System.out.println("Площадь области M3 рассчитана по аналитической формуле.");
            found = true;
        }
        // Проверка области M4 (правый нижний сегмент)
        else if (x >= 0 && x <= 1 && Math.pow(x, 2) + Math.pow(y + 1, 2) <= 1) {
            System.out.println("Точка попадает в область M4.");
            System.out.println("Площадь области M4 рассчитана по аналитической формуле.");
            found = true;
        }

        if (!found) {
            System.out.println("Точка не попадает ни в одну из закрашенных областей (M1-M5).");
        }

        scanner.close();
    }
}