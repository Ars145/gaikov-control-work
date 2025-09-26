import java.util.Locale;
import java.util.Scanner;

/**
 * Вариант №5 — Картинка 2, Задание 2.
 * Табулирование функции на отрезке [a, b] шагом h с использованием цикла while (предусловие):
 * y = { π − (x + π)^2,   если x < −π
 *     { π + cos x + 1,   если −π ≤ x ≤ π
 *     { π + (x − π)^2,   если x > π
 */
public class Task2_2 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Картинка 2, Задание 2 (цикл while). Введите a, b, h (через пробел):");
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
            while (x <= b + 1e-12) {
                printRow(x);
                x += h;
            }
        } else {
            while (x >= b - 1e-12) {
                printRow(x);
                x += h;
            }
        }
        System.out.println("-----------------------------------------");
    }

    private static void printRow(double x) {
        double y;
        if (x < -Math.PI) {
            y = Math.PI - Math.pow(x + Math.PI, 2);
        } else if (x <= Math.PI) {
            y = Math.PI + Math.cos(x) + 1.0;
        } else {
            y = Math.PI + Math.pow(x - Math.PI, 2);
        }
        System.out.printf(Locale.US, "%10.4f | %14.6f%n", x, y);
    }
}
