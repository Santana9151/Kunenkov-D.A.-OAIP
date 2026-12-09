public class Main {
    public static void main(String[] args) {
    double sum = 0;
    for (int a = 1; a <= 6; a++) {
        for (int b = 1; b <= 8; b++) {
            for (int c =1; c <= 10; c++) {

                sum += Math.log(a) +
                        Math.log10(b) +
                        Math.sqrt(c);
            }
        }
    }
    System.out.println("Результат = " + sum);
    }
}