import java.util.Locale;
import java.util.Scanner;

/**
 * Вариант №5 — Картинка 2, Задание 3.
 * Табулирование функции на отрезке [a, b] шагом h с использованием цикла do-while (постусловие):
 * y = { 0,            если x < 1
 *     { ln x / x,     если 1 ≤ x ≤ e
 *     { x^2 / e^3,    если x > e
 */
public class Task2_3 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Картинка 2, Задание 3 (цикл do-while). Введите a, b, h (через пробел):");
        System.out.print("a b h = ");
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double h = sc.nextDouble();

        if (h == 0) {
            System.out.println("Шаг h не должен быть равен нулю.");
            return;
        }
        if ((b - a) * h < 0) h = -h; // корректируем направление шага

        System.out.println("Таблица значений y(x):");
        System.out.println("-----------------------------------------");
        System.out.printf("%10s | %14s%n", "x", "y");
        System.out.println("-----------------------------------------");

        double x = a;
        if (h > 0) {
            do {
                printRow(x);
                x += h;
            } while (x <= b + 1e-12);
        } else {
            do {
                printRow(x);
                x += h;
            } while (x >= b - 1e-12);
        }
        System.out.println("-----------------------------------------");
    }

    private static void printRow(double x) {
        final double E = Math.E;
        double y;
        if (x < 1.0) {
            y = 0.0;
        } else if (x <= E) {
            y = Math.log(x) / x; // ln x / x
        } else {
            y = (x * x) / Math.pow(E, 3);
        }
        System.out.printf(Locale.US, "%10.4f | %14.6f%n", x, y);
    }
}
