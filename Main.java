import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите значение x: ");
        double x = scanner.nextDouble();

        System.out.print("Введите натуральное число k для epsilon (10^{-k}): ");
        int k = scanner.nextInt();

        double epsilon = Math.pow(10, -k);

        TaylorSinCalculator calculator = new TaylorSinCalculator();

        double taylorResult = calculator.computeTaylor(x, epsilon);

        double standardResult;
        if (x == 0) {
            standardResult = 1.0;
        } else {
            standardResult = Math.sin(x) / x;
        }

        String format = "%." + k + "f";
        System.out.printf("Результат по ряду Тейлора: " + format + "\n", taylorResult);
        System.out.printf("Результат через стандартные функции: " + format + "\n", standardResult);

        scanner.close();
    }
}
